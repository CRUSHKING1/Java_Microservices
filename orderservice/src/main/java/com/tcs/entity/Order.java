package com.tcs.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "order30")
public class Order {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY )
    private Long id;
    private Long productId;
    private Integer quantity;
    private Long userId;
    private Double totalPrice;
   

  
    
    
    public Order(Integer quantity, Double totalPrice,Long userId)
    {
    	this.quantity=quantity;
    	this.totalPrice=totalPrice;
    }
}