package com.tcs.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.tcs.dto.LaptopResponseDTO;



@FeignClient(name = "laptop-service", url = "http://localhost:30000")
public interface LaptopClient {
	
    @GetMapping("api/laptops/{id}")
    LaptopResponseDTO getLaptop(@PathVariable Integer id);
}