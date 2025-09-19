package com.employee.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employee.entity.Ticket;

public interface TicketRepo extends JpaRepository<Ticket,Integer>{

}
