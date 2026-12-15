package com.practice.demo.service;
import com.practice.demo.dtos.GetOrderResponseDto;

import java.util.List;

import org.springframework.stereotype.Service;
import com.practice.demo.repository.OrderRespository;
import com.practice.demo.repository.OrderproductsRepository;


@Service
public class OrderService {
	private final OrderRespository orderRepository;
	private final OrderproductsRepository orderProductRepository;
	 private final ProductRepository productRepository;
	
	public List<GetOrderResponseDto> getAllOrders() {
		return orderRepository.findAll();
	}
	
	
	
	
	
	
	
	
	
	
}
