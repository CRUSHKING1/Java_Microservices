package com.tcs.irctc.controller;

import com.tcs.irctc.dto.TicketRequestDTO;
import com.tcs.irctc.dto.TicketResponseDTO;
import com.tcs.irctc.exception.InvalidOperationException;
import com.tcs.irctc.exception.ResourceNotFoundException;
import com.tcs.irctc.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    // 1. Create a new booking (POST)
    @PostMapping
    public ResponseEntity<TicketResponseDTO> createBooking(@RequestBody TicketRequestDTO ticketDTO) throws ResourceNotFoundException {
        TicketResponseDTO response = ticketService.bookTicket(ticketDTO);
        return ResponseEntity.status(201).body(response);  // 201 Created response
    }
    // 2. Get all non-deleted tickets (GET)
    @GetMapping
    public ResponseEntity<List<TicketResponseDTO>> getAllNonDeletedTickets() {
        List<TicketResponseDTO> tickets = ticketService.getAllNonDeletedTickets();
        return ResponseEntity.ok(tickets);  // 200 OK response
    }

    // 3. Get a ticket by its ID (GET)
    @GetMapping("/{id}")
    public ResponseEntity<TicketResponseDTO> getTicketById(@PathVariable Long id) throws ResourceNotFoundException {
        TicketResponseDTO ticket = ticketService.getTicketById(id);
        return ResponseEntity.ok(ticket);  // 200 OK response
    }

    // 4. Update ticket details (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<TicketResponseDTO> updateTicketDetails(
            @PathVariable Long id,
            @RequestBody Map<String, String> updates) throws ResourceNotFoundException, InvalidOperationException {
        TicketResponseDTO updatedTicket = ticketService.updateTicketDetails(id, updates);
        return ResponseEntity.ok(updatedTicket);  // 200 OK response
    }

    // 5. Cancel ticket by ID (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<TicketResponseDTO> cancelTicketById(@PathVariable Long id) throws ResourceNotFoundException, InvalidOperationException {
        TicketResponseDTO canceledTicket = ticketService.cancelTicketById(id);
        return ResponseEntity.ok(canceledTicket);  // 200 OK response
    }

    // 6. Restore canceled ticket (PUT)
    @PutMapping("/{id}/restore")
    public ResponseEntity<TicketResponseDTO> restoreCancelTicket(@PathVariable Long id) throws ResourceNotFoundException, InvalidOperationException {
        TicketResponseDTO restoredTicket = ticketService.restoreCancelTicket(id);
        return ResponseEntity.ok(restoredTicket);  // 200 OK response
    }

    // 7. Search ticket by ID (GET) - Same as get by ID
    @GetMapping("/{id}/search")
    public ResponseEntity<TicketResponseDTO> searchTicket(@PathVariable Long id) throws ResourceNotFoundException {
        TicketResponseDTO ticket = ticketService.searchTicket(id);
        return ResponseEntity.ok(ticket);  // 200 OK response
    }

    // 8. Get all high-fare tickets (GET)
    @GetMapping("/high-fare")
    public ResponseEntity<List<TicketResponseDTO>> getHighFareTickets() {
        List<TicketResponseDTO> highFareTickets = ticketService.getHighFareTickets();
        return ResponseEntity.ok(highFareTickets);  // 200 OK response
    }

    // 9. Get tickets by travel date (POST)
    @GetMapping("/date")
    public ResponseEntity<List<TicketResponseDTO>> getTicketsByTravelDate(@RequestBody Map<String, String> map) throws InvalidOperationException {
        List<TicketResponseDTO> tickets = ticketService.getTicketsByTravelDate(map);
        return ResponseEntity.ok(tickets);  // 200 OK response
    }
}

