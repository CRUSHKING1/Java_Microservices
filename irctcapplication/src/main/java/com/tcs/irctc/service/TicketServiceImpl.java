package com.tcs.irctc.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.management.openmbean.InvalidOpenTypeException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tcs.irctc.dto.TicketRequestDTO;
import com.tcs.irctc.dto.TicketResponseDTO;
import com.tcs.irctc.entity.Ticket;
import com.tcs.irctc.entity.Train;
import com.tcs.irctc.exception.InvalidOperationException;
import com.tcs.irctc.exception.ResourceNotFoundException;
import com.tcs.irctc.repository.TicketRepository;
import com.tcs.irctc.repository.TrainRepository;
import com.tcs.irctc.utility.TicketMapper;

@Service
public class TicketServiceImpl implements TicketService {

	public TrainRepository trainrepo;
	public TicketRepository ticketrepo;
	public TicketMapper ticketmapper;
	
	
	//construter injection
	@Autowired
	public TicketServiceImpl(TrainRepository trainrepo, TicketRepository ticketrepo,TicketMapper ticketmapper) {
		this.trainrepo = trainrepo;
		this.ticketrepo = ticketrepo;
		this.ticketmapper=ticketmapper;
	}

	@Override
	public TicketResponseDTO bookTicket(TicketRequestDTO ticketDTO) throws ResourceNotFoundException {
		
		
		System.out.println(ticketDTO);
		
		
		Ticket ticket = ticketmapper.toEntity(ticketDTO);
		
		
		System.out.println(ticket);
		LocalDate today = LocalDate.now();

        if (ticket.getTravelDate().isBefore(today)) {
            throw new InvalidOpenTypeException("The travel date should be greter than or equal to present");
        }
		
		
		Train train=trainrepo.findById(ticket.getTrainId()).orElseThrow(()->new ResourceNotFoundException("Train Not Found"));
		
		
		if(train.getAvailableSeats()<=0)throw new ResourceNotFoundException("No Seats Available");
		
		train.setAvailableSeats(train.getAvailableSeats()-1);
		String seatType=ticket.getSeatType();
		Double fare=null;
		if(ticket.getBookingType().equalsIgnoreCase("TATKAL")) {
			
			if(seatType.equalsIgnoreCase("AC"))
			{   
				fare=train.getAcFare()*1.25;
				ticket.setFare(fare);
				
			}else if(seatType.equalsIgnoreCase("NON-AC")) {
				fare=train.getNonAcFare()*1.25;
			    ticket.setFare(fare);
			}else {
				fare=train.getSleeperFare()*1.25;
				ticket.setFare(fare);
			}
		}else{
			
			if(seatType.equalsIgnoreCase("AC"))
			{
				fare=train.getAcFare();
				ticket.setFare(fare);
			}else if(seatType.equalsIgnoreCase("NON-AC")) {
				fare=train.getNonAcFare()*1.25;
			    ticket.setFare(fare);
			}else {
				fare=train.getSleeperFare()*1.25;
				ticket.setFare(fare);
			}
			
		}
		ticket.setStatus("BOOKED");
		if(fare>2000)
		{
			ticket.setHighFareTicket(true);
		}else {
			ticket.setHighFareTicket(false);
		}
		ticket = ticketrepo.save(ticket);
		
		
		TicketResponseDTO responseDTO= ticketmapper.toResponseDTO(ticket);
		
		
		return responseDTO;
	}

	@Override
	public List<TicketResponseDTO> getAllNonDeletedTickets() {
		List<Ticket> tickets = ticketrepo.findByIsDeletedFalse();	
        return tickets.stream()
                      .map(ticketmapper::toResponseDTO)  // Use mapper for conversion
                      .collect(Collectors.toList());
        
	}

	@Override
	public TicketResponseDTO getTicketById(Long id) throws ResourceNotFoundException {
		
		Ticket ticket=new Ticket();
		ticket=ticketrepo.findById(id).orElseThrow(()->  new ResourceNotFoundException("Ticket with ID " + id + " not found"));
		
		return ticketmapper.toResponseDTO(ticket);
	}

	@Override
	public TicketResponseDTO updateTicketDetails(Long id, Map<String, String> map) throws ResourceNotFoundException, InvalidOperationException {
		
		Ticket ticket = ticketrepo.findById(id).orElseThrow(() -> 
        new ResourceNotFoundException("Ticket with ID " + id + " not found"));

    // Update fields based on the map
	    if (map.containsKey("travelDate")) {
	        String newTravelDate = map.get("travelDate");
	
	        // Parse the travelDate (assuming it's in a valid format like "yyyy-MM-dd")
	        try {
	            LocalDate updatedTravelDate = LocalDate.parse(newTravelDate);
	    		LocalDate today = LocalDate.now();

	            if (updatedTravelDate.isBefore(today)) {
	                throw new InvalidOpenTypeException("The travel date should be greter than or equal to present");
	            }
	            ticket.setTravelDate(updatedTravelDate);
	        } 
	        catch (Exception e) {
	            throw new InvalidOperationException("Invalid travel date format, expected format is yyyy-MM-dd");
	        }
	    }
	    
	    // You can add more fields here if necessary, like status, fare, etc.
	    // For example: 
	    // if (map.containsKey("status")) {
	    //     ticket.setStatus(map.get("status"));
	    // }

	    // Save the updated ticket back to the database
	    Ticket updatedTicket = ticketrepo.save(ticket);

	    // Return the updated ticket as a response DTO
	    return ticketmapper.toResponseDTO(updatedTicket);
}	        

	@Override
	public TicketResponseDTO cancelTicketById(Long id) throws ResourceNotFoundException, InvalidOperationException {
		Ticket ticket = ticketrepo.findById(id).orElseThrow(() -> 
       new ResourceNotFoundException("Ticket with ID " + id + " not found"));
        
	   if(ticket.getStatus().equals("BOOKED")){
		   Train train=trainrepo.findById(ticket.getTrainId()).orElseThrow(()->new ResourceNotFoundException("Train Not Found"));

		   if(train.getAvailableSeats()<=0)throw new ResourceNotFoundException("No Seats Available");
			
			train.setAvailableSeats(train.getAvailableSeats()+1);
			
		    ticket.setStatus("CANCELLED");
	   }else if(ticket.getStatus().equalsIgnoreCase("Cancelled")){
		   
		   throw  new InvalidOperationException("Ticket with ID " + id + "can't perform operation");
	   }
	   		
		return ticketmapper.toResponseDTO(ticketrepo.save(ticket));
	}

	@Override
	public TicketResponseDTO restoreCancelTicket(Long id) throws ResourceNotFoundException, InvalidOperationException {
		Ticket ticket = ticketrepo.findById(id).orElseThrow(() -> 
	       new ResourceNotFoundException("Ticket with ID " + id + " not found"));
	        
		   if(ticket.getStatus().equals("BOOKED")){
			   throw  new InvalidOperationException("Ticket with ID " + id + "can't perform operation");
			  
		   }else if(ticket.getStatus().equalsIgnoreCase("CANCELLED")){
			   
			   Train train=trainrepo.findById(ticket.getTrainId()).orElseThrow(()->new ResourceNotFoundException("Train Not Found"));

			   if(train.getAvailableSeats()<=0)throw new ResourceNotFoundException("No Seats Available");
				
				train.setAvailableSeats(train.getAvailableSeats()-1);
			   
			   ticket.setStatus("BOOKED");							 
		   }	   		
		return ticketmapper.toResponseDTO(ticketrepo.save(ticket));
	}

	@Override
	public TicketResponseDTO searchTicket(Long id) throws ResourceNotFoundException {
		Ticket ticket=new Ticket();
		ticket=ticketrepo.findById(id).orElseThrow(()->  new ResourceNotFoundException("Ticket with ID " + id + " not found"));
		return ticketmapper.toResponseDTO(ticket);

	}

	@Override
	public List<TicketResponseDTO> getHighFareTickets() {
	    // Fetch tickets with fare greater than 2000
	    List<Ticket> highFareTickets = ticketrepo.findByFareGreaterThan(2000.0);

	    // Convert each Ticket entity to TicketResponseDTO and return the list
	    return highFareTickets.stream()
	                           .map(ticketmapper::toResponseDTO) // Use the mapper to convert entities to DTOs
	                           .collect(Collectors.toList());
	}

	@Override
	public List<TicketResponseDTO> getTicketsByTravelDate(Map<String, String> map) throws InvalidOperationException {
	    // Ensure that the map contains the "travelDate" key
	    if (map == null || !map.containsKey("travelDate")) {
	        throw new InvalidOperationException("The map must contain a 'travelDate' key.");
	    }

	    // Extract the travelDate value from the map and parse it to LocalDate
	    String travelDateString = map.get("travelDate");
	    LocalDate travelDate = null;
	    
	    try {
	        travelDate = LocalDate.parse(travelDateString); // Parse the date string to LocalDate
	    } catch (Exception e) {
	        throw new InvalidOperationException("Invalid date format. Expected format: yyyy-MM-dd");
	    }

	    // Query the repository to get tickets with the matching travelDate
	    List<Ticket> tickets = ticketrepo.findByTravelDate(travelDate);

	    // Map the Ticket entities to TicketResponseDTO
	    return tickets.stream()
	                  .map(ticketmapper::toResponseDTO)
	                  .collect(Collectors.toList());
	}

}
