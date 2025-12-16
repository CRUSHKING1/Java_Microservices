package com.tcs.irctc.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.tcs.irctc.dto.TicketRequestDTO;
import com.tcs.irctc.dto.TicketResponseDTO;
import com.tcs.irctc.exception.InvalidOperationException;
import com.tcs.irctc.exception.ResourceNotFoundException;
import com.tcs.irctc.repository.TicketRepository;
import com.tcs.irctc.repository.TrainRepository;


public interface TicketService {
    
	TicketResponseDTO bookTicket(TicketRequestDTO ticketDTO) throws ResourceNotFoundException;
	List<TicketResponseDTO> getAllNonDeletedTickets();
	TicketResponseDTO getTicketById(Long id) throws ResourceNotFoundException;
	TicketResponseDTO updateTicketDetails(Long id,Map<String, String> map) throws ResourceNotFoundException, InvalidOperationException;
	TicketResponseDTO cancelTicketById(Long id) throws ResourceNotFoundException, InvalidOperationException;
	TicketResponseDTO restoreCancelTicket(Long id) throws ResourceNotFoundException, InvalidOperationException;
	TicketResponseDTO searchTicket(Long id) throws ResourceNotFoundException;//same as get by id
	List<TicketResponseDTO> getHighFareTickets();
	List<TicketResponseDTO> getTicketsByTravelDate(Map<String, String>map) throws InvalidOperationException;
	//another need to be implemneted
	
	
	
	
	 
	
}
