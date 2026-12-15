package com.practice.demo.model;
import jakarta.persistence.FetchType; 
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity // class replicated as a table
@Table(name = "products")
public class Product extends BaseEntity {

	@Column(nullable = false)
	private String title;
	@Column(columnDefinition = "text")
	private String description;
	private BigDecimal price;
	private String image; 
	@Column(nullable=false)
	private BigDecimal rating;
	
	
//	@ManyToOne //many products can have one category 
	//by default it populates the categories in the product getAll queries too 
	//fix : 
//	LAZY, association never touched  →  1 query        ✅ best case
//	LAZY, association touched N times →  1 + N queries  ❌ worst case
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="category_id",nullable=false)
	private Category category ;
	
	
	//Hibernate reads the product, sees category_id = 5, and immediately stops to go fetch that category. Then the next product. This is the N+1 problem: 1 query for the list, then N more for the relationships.
//	With LAZY (your fix)
//	SELECT * FROM products;        -- that's it. One query. Done.
	
	//Only if your code does product.getCategory().getName() does Hibernate fire:
	
//	Why are the defaults opposite for @ManyToOne vs @OneToMany?
//			Look at the shape of your data:
//			Category  1 ──────── * Product
//			   │                      │
//			   └── "Shoes"            └── one product has exactly ONE category
//			@ManyToOne (Product → Category): bounded cost.
//			Every product has exactly one category. Loading it costs 1 extra row. JPA's reasoning: "you almost certainly want the category name anyway, and it can't blow up in size." So → default EAGER.
//			@OneToMany (Category → Products): unbounded cost.
//			One category could have 10,000 products. If that were eager, then categoryRepository.findAll() would silently pull 10,000 × every product row into memory the instant you loaded a single category. That's a memory bomb. So → default LAZY.
//			The rule of thumb: JPA defaults to whichever choice can't explode. ManyToOne is capped at 1. OneToMany is uncapped.
//			So why did you need to override @ManyToOne?
//			Because the "can't explode per entity" logic ignores the list problem.
//			Per product: 1 extra row — fine.
//			Across 100 products: 101 queries — terrible.
//			The default protects one row at a time, but punishes you at query time. Since you're loading a whole list in getAllProducts(), LAZY is right.
//			The catch (why I mentioned LazyInitializationException)
//			LAZY hands back a proxy. That proxy is only usable while the Hibernate session is open.
//			Here's the timeline of a typical request:
//			1. Controller calls service.getProductById(1)
//			2. Service opens session  ──────────┐ session OPEN
//			3. Hibernate returns Product with a lazy proxy for category
//			4. Service returns Product to controller
//			5. Jackson starts serializing → calls getCategory().getName()
//			6. Proxy wakes up, tries to run SQL ─┘ session already CLOSED
//			7. 💥 LazyInitializationException: could not initialize proxy
//			So LAZY trades one problem (slow queries) for another (lazy proxy with no session).
	
	
}
