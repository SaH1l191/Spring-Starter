package com.practice.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.practice.demo.dtos.CreateProductRequestDto;
import com.practice.demo.dtos.GetProductResponseDto;
import com.practice.demo.dtos.GetProductWithDetailsResponseDto;
import com.practice.demo.model.Category;
import com.practice.demo.model.Product;
import com.practice.demo.repository.CategoryRepository;
import com.practice.demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

	private final ProductRepository productRepository;
	private final CategoryService categoryService;

//	public List<Product> getAllProducts() {
//		return productRepository.findAll();
//	}
	
	public List<GetProductResponseDto> getAllProducts() {
		return 
				productRepository.findAll().stream()
				.map(p -> GetProductResponseDto.builder()
	                    .id(p.getId())
	                    .title(p.getTitle())
	                    .description(p.getDescription())
	                    .price(p.getPrice())      // entity: prices → DTO: price
	                    .image(p.getImage())
	                    .rating(p.getRating())
	                    .build())
			//	 .toList(); // search here why plain toList() was giving error 
				.collect(Collectors.toList());
	}

	public Product getProductById(Long id) {
		return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
	}

	public Product createProduct(CreateProductRequestDto requestDto) {
		
		
		Category category = categoryService.getCategoryById(
				requestDto.getCategoryId());
		
		
		Product newProduct = Product.builder().title(requestDto.getTitle()).description(requestDto.getDescription())
				.category(category)
				.price(requestDto.getPrices()).image(requestDto.getImage())
				.rating(requestDto.getRating()).build();
		System.out.println(newProduct);
		return productRepository.save(newProduct);
	}
	public void deleteProduct(Long id) {
		productRepository.deleteById(id);
	}
	public List<Product>getProductByCategory(String category){
		return productRepository.findByCategory(category);
	}

	public List<String> getAllCategories(){
		return productRepository.findAllCategories();
	}
	public GetProductWithDetailsResponseDto
	getProductWithDetailsById(Long id) {
		List<Product> products =  productRepository.findProductWithDeailsById(id);
		//if 
		if(products.isEmpty()) {
			throw new RuntimeException("Product List empty");
		}
				
		Product p =products.get(0);
				 
				return GetProductWithDetailsResponseDto 
				.builder()
				.id(p.getId())
                .title(p.getTitle())
                .description(p.getDescription())
                .price(p.getPrice())
                .category(p.getCategory().getName())
                .image(p.getImage())
                .rating(p.getRating())
                .build();
	}
	
	
}
