package com.tcs.irctc.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "trains")
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
public class Train {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long trainId; // Unique identifier for the train

    private String source; // Source station

    private String destination; // Destination station

    private Double acFare; // Fare for AC seat

    private Double nonAcFare; // Fare for Non-AC seat

    private Double sleeperFare; // Fare for Sleeper seat
   
    @Column(nullable = false) // Column must not be null in the database
    private Integer availableSeats = 100; // Default value of 100 available seats

}
