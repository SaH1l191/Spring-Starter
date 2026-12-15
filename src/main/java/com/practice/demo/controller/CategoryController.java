package com.practice.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.demo.dtos.CreateCategoryRequestDto;
import com.practice.demo.model.Category;
import com.practice.demo.service.CategoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {
	private final CategoryService categoryService;
	
	@PostMapping
	public Category createCategory(@RequestBody
			CreateCategoryRequestDto categoryDto) {
		return categoryService.createCategory(categoryDto);
	}
	
	@GetMapping
	public List<Category>getAllCategories(){
		return categoryService.getAllCategories()
;	}
	
	@GetMapping("/{id}")
	public Category getCategoryById(@PathVariable Long id) {
		return categoryService.getCategoryById(id);
	}
	
}
