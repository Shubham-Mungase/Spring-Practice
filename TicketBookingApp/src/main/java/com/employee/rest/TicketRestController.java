package com.employee.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.employee.entity.Ticket;
import com.employee.serviceImpl.TicketServiceImpl;

import jakarta.websocket.server.PathParam;

@RestController
public class TicketRestController {

	@Autowired
	private TicketServiceImpl serviceImpl;
	
	@PostMapping(value="/ticket",
			consumes = "application/json",
			produces = "application/json")
	public ResponseEntity<Ticket> confirmTicket(@RequestBody Ticket ticket)
	{
		Ticket confirmTicket = serviceImpl.confirmTicket(ticket);
		return new ResponseEntity<>(confirmTicket,HttpStatus.CREATED);
	}
	@GetMapping(value="/getticket/{id}")
	public ResponseEntity<Ticket> getTicket(@PathParam("id") Integer id )
	{
		Ticket ticket = serviceImpl.getTicketById(id);
		return new ResponseEntity<>(ticket,HttpStatus.OK);
	}
	
	@GetMapping(value="/alltickets")
	public ResponseEntity<List<Ticket>> getAllTicket()
	{
		List<Ticket> allTickets = serviceImpl.getAllTickets();
		return new ResponseEntity<>(allTickets,HttpStatus.OK);
		
	}
}
