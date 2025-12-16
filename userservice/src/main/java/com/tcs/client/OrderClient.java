package com.tcs.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.tcs.dto.OrderResponse;



@FeignClient(name = "order-service", url = "http://localhost:30000")
public interface OrderClient {
	
    @GetMapping("orders/user/order/{id}")
    List<OrderResponse>getAllOrdersByUserId(@PathVariable long id);
    
    @GetMapping("/orders/{id}")
    OrderResponse getOrderByOrderid(@PathVariable long id);
}