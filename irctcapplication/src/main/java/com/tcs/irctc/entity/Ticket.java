package com.tcs.irctc.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.sql.Timestamp;

@Entity
@Table(name = "Tickets")  
@Data  
@NoArgsConstructor  
@AllArgsConstructor  
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // Primary key

    private String passengerName;  // Passenger's full name

    private String email;  // Passenger's email address

    private Long trainId;  // Train Id

    private String source;  // Boarding station

    private String destination;  // Destination station

    private String seatType;  // AC/Non-AC/Sleeper

    private String bookingType;  // Normal/Tatkal

    private Double fare;  // Calculated fare

    private LocalDate travelDate;  // Travel date (Journey date)

    private String status;  // BOOKED/CANCELLED/COMPLETED

    private Boolean isDeleted = false;  // Soft delete flag (default to false)

    @CreationTimestamp
    private Timestamp createdAt;  // Record creation time
    
    @UpdateTimestamp
    private Timestamp updatedAt;  // Record update time

    private Boolean highFareTicket;  // True if fare > 2000

	public Ticket(String passengerName, String email, Long trainId, String source, String destination, String seatType,
			String bookingType, LocalDate travelDate) {
		super();
		this.passengerName = passengerName;
		this.email = email;
		this.trainId = trainId;
		this.source = source;
		this.destination = destination;
		this.seatType = seatType;
		this.bookingType = bookingType;
		this.travelDate = travelDate;
	}

    
}
