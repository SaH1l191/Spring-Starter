package com.practice.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.practice.demo.dtos.CreateProductRequestDto;
import com.practice.demo.dtos.GetProductResponseDto; 
import com.practice.demo.dtos.GetProductWithDetailsResponseDto;
import com.practice.demo.model.Product; 
import com.practice.demo.service.ProductService;

import lombok.RequiredArgsConstructor;
 

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/product")
public class ProductController {
	private final ProductService productService;
	
	@GetMapping
	public List<GetProductResponseDto>getAllProducts() {
		return productService.getAllProducts();
	}
	 
	@PostMapping
	public Product createProduct(@RequestBody CreateProductRequestDto requestDto ) {
		return productService.createProduct(requestDto);
	}
	
	@DeleteMapping("/{id}")
	public void deleteProduct(@PathVariable Long id) {
		productService.deleteProduct(id);
	}
	
//	@GetMapping("/category/{category}")
//	public List<Product>getProductByCategory(@RequestParam String category){
//		return productService.getProductByCategory(category);
//	}
	
	@GetMapping("/search")
	public List<Product>getProductByCategory(@RequestParam("categoryName")
	String category){
		return productService.getProductByCategory(category);
	}
	
	//raw queries 
	@GetMapping("/categories")
	public List<String>getAllCategories(){
		return productService.getAllCategories(); 			
	}
	@GetMapping("/{id}/details")
	public GetProductWithDetailsResponseDto 
	getProductWithDetailsById(@PathVariable Long id) {
			return productService.getProductWithDetailsById(id); 
	}
	
	
}
