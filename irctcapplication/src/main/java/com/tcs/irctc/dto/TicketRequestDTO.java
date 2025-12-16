package com.tcs.irctc.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TicketRequestDTO {

	    private String passengerName;  // Passenger's full name

	    private String email;  // Passenger's email address

	    private Long trainId;  // Train Id

	    private String source;  // Boarding station

	    private String destination;  // Destination station

	    private String seatType;  // AC/Non-AC/Sleeper
	    
	    private String bookingType;  // Normal/Tatkal
	    
	    private LocalDate travelDate;  // Travel date (Journey date)

}
