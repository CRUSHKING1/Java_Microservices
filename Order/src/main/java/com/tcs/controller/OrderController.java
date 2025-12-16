package com.tcs.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import com.tcs.dto.*;

import reactor.core.publisher.Mono;
@RestController
@RequestMapping("/api/v1")
public class OrderController {

    private final WebClient webClient;

    public OrderController(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    @GetMapping("/order/{id}")
    public Mono<OrderResponseDto> getOrder(@PathVariable int id) {
        return webClient.get()
                .uri("http://user-service/api/v1/user/{id}", id)
                .retrieve()
                .bodyToMono(User.class)
                .map(user -> new OrderResponseDto(
                        10001, "laptop", 45000.8,
                        user.getId(), user.getName(), user.getEmail()
                ));
    }
}