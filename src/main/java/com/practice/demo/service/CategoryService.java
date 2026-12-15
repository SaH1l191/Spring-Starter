package com.practice.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.practice.demo.dtos.CreateCategoryRequestDto;
import com.practice.demo.model.Category;
import com.practice.demo.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService {
	private final CategoryRepository categoryRepository;
	
	public Category createCategory(CreateCategoryRequestDto
			requestDto) {
		Category newCategory  = Category.builder()
				.name(requestDto.getName()).build();
		
		return categoryRepository.save(newCategory);
	}
	
	public List<Category> getAllCategories(){
		return categoryRepository.findAll();
	}
	
	public void deleteCategory(Long id) {
		categoryRepository.deleteById(id);
	}
	
	public Category getCategoryById(Long id) {
		return categoryRepository.findById(id).
				orElseThrow(() -> 
				new RuntimeException("Category not found"));
	}
	
	
	
	
}
