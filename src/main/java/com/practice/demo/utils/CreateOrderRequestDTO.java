package com.practice.demo.utils; 
import java.util.List;

import com.practice.demo.dtos.OrderItemRequestDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateOrderRequestDTO {

    private List<OrderItemRequestDto> orderItems;
    
}