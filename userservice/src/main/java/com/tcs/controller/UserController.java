package com.tcs.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tcs.dto.OrderResponse;
import com.tcs.entity.User;
import com.tcs.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // ---------------- Add User ----------------
    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        return ResponseEntity.ok(service.addUser(user));
    }

    // ---------------- Get All Users ----------------
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(service.getAllUser());
    }

    // ---------------- Get User by ID ----------------
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable long id) {
        return ResponseEntity.ok(service.getUserById(id));
    }

    // ---------------- Update User by ID ----------------
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable long id,
            @RequestBody User user) {

        return ResponseEntity.ok(service.updateUserbyId(id, user));
    }

    // ---------------- Delete User by ID ----------------
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable long id) {
        return ResponseEntity.ok(service.deleteUserById(id));
    }

    // ---------------- Get all Orders of a User ----------------
    @GetMapping("/{id}/orders")
    public ResponseEntity<List<OrderResponse>> getAllOrders(@PathVariable long id) {
        return ResponseEntity.ok(service.getAllOrders(id));
    }

    // ---------------- Get Order by Order ID ----------------
    @GetMapping("/orders/{orderId}")
    public ResponseEntity<OrderResponse> getOrderById(@PathVariable long orderId) {
        return ResponseEntity.ok(service.getOrderById(orderId));
    }
}
