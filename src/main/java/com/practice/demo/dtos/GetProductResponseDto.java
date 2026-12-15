package com.practice.demo.dtos;

import java.math.BigDecimal;

import lombok.AllArgsConstructor; 
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder; 


//way1 - manually creating fields like this 
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//@Builder
//public class GetProductResponseDto {
//	private Long id;
//	private String title;
//	private String description;
//	private BigDecimal prices;
//	private String image ;
//	private String rating ;
//}



//way2  : 
//creating using inheritance for other dtos 

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class GetProductResponseDto {
	private Long id;
	private String title;
	private String description;
	private BigDecimal price;
	private String image ;
	private BigDecimal rating ;
}







