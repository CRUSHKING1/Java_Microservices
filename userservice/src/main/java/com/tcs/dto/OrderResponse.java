package com.tcs.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderResponse {
   
	private Long id;
    private Long productId;
    private Integer quantity;
    private Long userId;
    private Double totalPrice;
   
} 
