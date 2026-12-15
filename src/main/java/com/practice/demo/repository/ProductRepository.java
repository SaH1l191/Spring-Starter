package com.practice.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.practice.demo.model.Product;
 

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

	List<Product>findByCategory(String category);
	//Spring Data JPA has a feature called Query Method Derivation.
	//spring breaks it down as : 
	//find -> select 
	//By -> Apply a condition 
	//Category -> Entity field name
	//Strin category -> Value to search for
	
	
 	//more : https://docs.spring.io/spring-data/jpa/reference/repositories/query-methods-details.html?utm_source=chatgpt.com
	
	
	//write Raw queries
//	@Query(
//			nativeQuery = true,
//			value="SELECT DISTINCT(category_id) FROM products")
//	"SELECT DISTINCT c.name FROM Product p JOIN p.category c");
//	List<String>findAllCategories();
	
	@Query("SELECT DISTINCT c.name FROM Product p JOIN p.category c")
	List<String> findAllCategories();
	
	
	
	 //this qurey receives two ids fetched from p.category_id , and from c.* -> throws error 
//	@Query(nativeQuery = true,
//			value ="SELECT p.*,c.* FROM products p INNER JOIN category c on p.category_id=c.id where p.id = :id")
	@Query(nativeQuery = true,
	value ="SELECT p FROM Product p JOIN FETCH p.category")
	List<Product>findProductWithDeailsById(Long id);
	////:id -> incoming ID
	
	
	
	
	
	
	
	
	
	
	
	
	
}
