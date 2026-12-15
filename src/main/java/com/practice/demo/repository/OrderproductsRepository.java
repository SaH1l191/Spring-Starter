package com.practice.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.practice.demo.model.Order;
import com.practice.demo.model.OrderProducts;

public interface OrderproductsRepository 
extends JpaRepository<OrderProducts, Long>{
	List<OrderProducts>findByOrderId(Long orderId);
	
	@Query("SELECT op from OrderProducts op JOIN FETCH op.product WHERE op.order=:order")
	List<OrderProducts> findByOrderWithProduct(Order order);
} 
 