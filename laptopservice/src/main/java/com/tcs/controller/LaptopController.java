package com.tcs.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tcs.entity.Laptop;
import com.tcs.exception.LaptopNotFound;
import com.tcs.service.LaptopService;

@RestController
@RequestMapping("/api/laptops")
public class LaptopController {

    @Autowired
    private LaptopService laptopService;

    // Add Laptop
    @PostMapping
    public ResponseEntity<Laptop> addLaptop(@RequestBody Laptop laptop) {
        Laptop savedLaptop = laptopService.addLaptop(laptop);
        return new ResponseEntity<>(savedLaptop, HttpStatus.CREATED);
    }

    // Get Laptop by ID
    @GetMapping("/{id}")
    public ResponseEntity<Laptop> getLaptopById(@PathVariable Integer id) throws LaptopNotFound {
        Laptop laptop = laptopService.getLaptopById(id);
        return ResponseEntity.ok(laptop);
    }

    // Get All Laptops
    @GetMapping
    public ResponseEntity<List<Laptop>> getAllLaptops() {
        List<Laptop> laptops = laptopService.getAllLaptop();
        return ResponseEntity.ok(laptops);
    }

    // Update Laptop
    @PutMapping("/{id}")
    public ResponseEntity<Laptop> updateLaptop(
            @PathVariable Integer id,
            @RequestBody Laptop laptop) throws LaptopNotFound {

        Laptop updatedLaptop = laptopService.updateLaptopDetails(id, laptop);
        return ResponseEntity.ok(updatedLaptop);
    }

    // Delete Laptop
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteLaptop(@PathVariable Integer id) throws LaptopNotFound {
        String message = laptopService.deleteLaptopById(id);
        return ResponseEntity.ok(message);
    }
}
