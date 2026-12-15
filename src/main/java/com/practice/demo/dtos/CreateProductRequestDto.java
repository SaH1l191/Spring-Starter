package com.practice.demo.dtos;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateProductRequestDto {
	  
	private String title; 
	private String description;
	private BigDecimal prices;
	private String image;
	private Long categoryId;
	private BigDecimal rating;
}
