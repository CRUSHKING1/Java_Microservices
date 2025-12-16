package com.tcs.irctc.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.irctc.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
	List<Ticket> findByIsDeletedFalse();
    List<Ticket> findByFareGreaterThan(Double fare);
	List<Ticket> findByTravelDate(LocalDate travelDate);

}
