Let's build it from the ground up, because N+1 only makes sense if you see which query is the "1" and which are the "N".
Step 1: Your data model
category                      products
┌────┬──────────┐            ┌────┬─────────┬──────────────┐
│ id │ name     │            │ id │ title   │ category_id  │
├────┼──────────┤            ├────┼─────────┼──────────────┤
│  1 │ Shoes    │◄───────────│ 10 │ Nike X  │ 1            │
│  2 │ Shirts   │◄───────────│ 11 │ Adidas  │ 1            │
│  3 │ Hats     │◄───────────│ 12 │ Polo    │ 2            │
└────┴──────────┘            │ 13 │ Cap     │ 3            │
                             └────┴─────────┴──────────────┘
Relationship: many products → one category. That's your @ManyToOne.
Step 2: The request
// GET /api/v1/product   → 4 products returned
public List<GetProductResponseDto> getAllProducts() {
    return productRepository.findAll().stream()
        .map(p -> GetProductResponseDto.builder()
                .id(p.getId())
                .title(p.getTitle())
                ...
                .build())
        .toList();
}
The controller then serializes each DTO to JSON. To do that it must read p.getCategory().getName() for every product.
Step 3: What Hibernate actually sends to the database
Here's the part that's invisible in Java code. Watch the SQL log:
-- The "1"
SELECT id, title, description, price, image, rating, category_id
FROM products;
→ returns 4 rows

-- Now Hibernate needs each product's category...

-- The "N" begins
SELECT * FROM category WHERE id = 1;   ← for Nike X
SELECT * FROM category WHERE id = 1;   ← for Adidas   (same category, again!)
SELECT * FROM category WHERE id = 2;   ← for Polo
SELECT * FROM category WHERE id = 3;   ← for Cap
Count them: 1 + 4 = 5 queries.
If you had 100 products → 1 + 100 = 101 queries.
If you had 10,000 products → 10,001 queries.
   1 query  ──────────────────────────────────►  fetch all products
   N queries ──► ──► ──► ──► ──► ──► ──► ──► ──►  one per product
             ▲
             └── this is the "N+1"
That's the whole name: 1 initial query + N follow-up queries.
Step 4: Why does Hibernate do this?
Because of fetch = FetchType.LAZY on your category field:
@ManyToOne(fetch = FetchType.LAZY)   // ← this line
@JoinColumn(name = "category_id", nullable = false)
private Category category;
Here's what happens inside Hibernate after query #1 returns:
Row: id=10, title="Nike X", category_id=1
                          │
                          ▼
     Hibernate does NOT run a query.
     It hands you a PROXY — a placeholder object:
     
     CategoryProxy {
         id = 1,          ← only the ID is known
         initialized = false,
         name = ???       ← not loaded yet
     }
This is lazy loading: "I'll get the category later, only if someone actually asks for it."
Then your serialization code calls p.getCategory().getName(). The proxy wakes up, realizes it's empty, and fires its own query to fill itself in. Do that once per product → N queries.
The key insight: Hibernate can't know in advance that you'll need 4 different categories. It sees category_id = 1 for product #1 and loads category 1. Then it sees category_id = 1 again for product #2 — and loads category 1 again, because the proxy is a brand-new object that doesn't know its sibling already loaded the same row.
Step 5: Why is this bad?
Not because 101 queries is many — it's because of round-trip latency.
One query:    [app] ──── network ────► [DB] ──── network ────► [app]
              ~1-5 ms round trip

101 queries:  101 × 3ms = ~303 ms spent doing NOTHING but waiting
              for the network to come back.
A single JOIN would do the same work in one round trip (~5 ms). So N+1 turns a 5 ms endpoint into a 300 ms endpoint — and it gets proportionally worse as your data grows. It's the classic "works great in dev with 3 rows, melts down in production with 10,000 rows."
Step 6: The fix
Tell Hibernate to load both tables in one query:
@Query("SELECT p FROM Product p JOIN FETCH p.category")
List<Product> findAllWithCategory();
Hibernate generates:
SELECT p.*, c.* FROM products p
LEFT OUTER JOIN category c ON p.category_id = c.id;
Now look at what comes back:
Row: id=10, title="Nike X", category_id=1, c.id=1, c.name="Shoes"
                      │
                      ▼
     Product {
         title = "Nike X",
         category = Category { id=1, name="Shoes", initialized=true } ✅
     }
The category is already a real object — no proxy, no wake-up, no second query. You can call getName() all day and the database never hears about it.
Before (LAZY):        1 + N queries
After (JOIN FETCH):   1 query   ✅
JOIN FETCH is a JPA-level instruction — it changes how Hibernate builds objects, which is exactly why your native SELECT p.*, c.name couldn't do it. Native SQL only produces columns; it knows nothing about your object graph.
Step 7: How this maps onto your code
Your ProductService.getProductWithDetailsById() loads one product, so N=1 and the cost is 2 queries instead of 1 — not a crisis, but the same mechanism:
productRepository.findProductWithDetailsById(id)   // query 1: SELECT p.* FROM products ...
     .stream()
     .findFirst()
     .map(prod -> ... .categoryName(prod.getCategory().getName()) ...)  // query 2: SELECT * FROM category WHERE id=?
And the trap: if the repository method's transaction has already closed when you call .getCategory(), query 2 can never run → LazyInitializationException. That's why I flagged @Transactional(readOnly = true) earlier — it holds the session open across both queries.
The rule of thumb: if you're loading a list and you'll touch the association on every element, lazy loading is guaranteed to be N+1. Use JOIN FETCH (or @EntityGraph) up front.




Part 1: Does FetchType.LAZY fix N+1?
No — LAZY is what causes N+1. It's the fix for a different problem.
You've got the right instinct. Let me make it precise:
 	Solves	Creates
EAGER	N+1 (association always joined)	Over-fetching — you pay for the category even when you only read title
LAZY	Over-fetching — 0 extra queries if you never touch it	N+1 — if you do touch it on every element
Concrete comparison, 1000 products:
Need only titles:
  EAGER → 1 query, but drags category columns along anyway  ← wasted
  LAZY  → 1 query  ✅

Need category on every product:
  EAGER → 1 query (join)  ✅
  LAZY  → 1001 queries   ❌  ← N+1
So LAZY and N+1 are in direct tension. LAZY's entire philosophy is "fetch only when asked" — and being asked 1000 times means 1000 fetches. LAZY is still the right default, because it never over-fetches by accident; you then opt into an efficient fetch strategy per query.




ways : 
DTO projection (SELECT new Dto(...) or interface projection)
JOIN FETCH in JPQL		Works on entities; can't paginate a fetched collection easily (MultipleBagFetchException)
@EntityGraph(attributePaths="category")	:	Declarative, no JPQL needed — attach to a derived query method



Sometimes, entity class has a reference of enum and if you want to persist it, you can use @Enumerated annotation
public class Customer {
    private Integer customerId;
    private String emailId;
    private String name;
    private LocalDate dateOfBirth;
    private CustomerType customerType;
	//getters and setters
}
public enum CustomerType{
    SILVER,GOLD,PLATINUM;
}

this can be done this way : 
This can be done using JPA annotations as follows:
    @Entity
    public class Customer {
        @Id
        @Column(name="customer_id")
        private Integer customerId;
        @Column(name="email_id")
    	private String emailId;
    	private String name;
        @Column(name="date_of_birth")
    	private LocalDate dateOfBirth;
        @Enumerated(EnumType.STRING)
        private CustomerType customerType;
    	//getters and setters
    }
@Enumerated(EnumType.STRING) specifies that the enum will be written and read from the corresponding database column as a String. So, customerType set to SILVER will be persisted as SILVER. 
@Enumerated(EnumType.ORDINAL) specifies that the enum will be persisted as an integer value. So, customerType set to SILVER will be persisted as 0 and customerType set to GOLD will be persisted as 1. The default is EnumType.ORDINAL.











