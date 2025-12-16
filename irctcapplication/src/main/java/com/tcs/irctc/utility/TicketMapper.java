package com.tcs.irctc.utility;

import org.springframework.stereotype.Component;

import com.tcs.irctc.dto.TicketRequestDTO;
import com.tcs.irctc.dto.TicketResponseDTO;
import com.tcs.irctc.entity.Ticket;

@Component
public class TicketMapper {

    public Ticket toEntity(TicketRequestDTO dto) {
        Ticket ticket = new Ticket();
        ticket.setPassengerName(dto.getPassengerName());
        ticket.setEmail(dto.getEmail());
        ticket.setTrainId(dto.getTrainId());
        ticket.setSource(dto.getSource());
        ticket.setDestination(dto.getDestination());
        ticket.setSeatType(dto.getSeatType());
        ticket.setBookingType(dto.getBookingType());
        ticket.setTravelDate(dto.getTravelDate());
        return ticket;
    }

    // Convert Ticket Entity to TicketResponseD

    public TicketResponseDTO toResponseDTO(Ticket ticket) {
        TicketResponseDTO responseDTO = new TicketResponseDTO();
        responseDTO.setId(ticket.getId());
        responseDTO.setPassengerName(ticket.getPassengerName());
        responseDTO.setEmail(ticket.getEmail());
        responseDTO.setTrainId(ticket.getTrainId());
        responseDTO.setSource(ticket.getSource());
        responseDTO.setDestination(ticket.getDestination());
        responseDTO.setSeatType(ticket.getSeatType());
        responseDTO.setBookingType(ticket.getBookingType());
        responseDTO.setTravelDate(ticket.getTravelDate());
        responseDTO.setStatus(ticket.getStatus());
        responseDTO.setFare(ticket.getFare());
        return responseDTO;
    }
    
    
    
}

