package com.employee.service;

import java.util.List;

import com.employee.entity.Ticket;

public interface TicketService {

	public Ticket confirmTicket(Ticket ticket);
	public Ticket getTicketById(Integer id);
	public List<Ticket> getAllTickets();
}
