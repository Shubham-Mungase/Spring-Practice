package com.employee.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.entity.Ticket;
import com.employee.repo.TicketRepo;
import com.employee.service.TicketService;

@Service
public class TicketServiceImpl implements TicketService{

	@Autowired
	private TicketRepo repo;
	
	@Override
	public Ticket confirmTicket(Ticket ticket) {
		ticket.setStatus("Confirm");
		Ticket save = repo.save(ticket);
		return save;
	}

	@Override
	public Ticket getTicketById(Integer id) {
		return repo.findById(id).orElseThrow();
	}

	@Override
	public List<Ticket> getAllTickets() {
		return repo.findAll();
	}
}
