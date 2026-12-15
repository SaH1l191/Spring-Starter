package com.practice.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.demo.model.Order;

public interface OrderRespository extends
JpaRepository<Order, Long>{
	
}
