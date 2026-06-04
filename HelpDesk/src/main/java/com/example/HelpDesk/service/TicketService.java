package com.example.HelpDesk.service;


import com.example.HelpDesk.entity.Ticket;
import com.example.HelpDesk.repository.TicketRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;


@Service
public class TicketService {



    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    //create ticket

    @Transactional
    public Ticket createTicket(Ticket ticket) {
        //ticket.setId(null);
        return ticketRepository.save(ticket);
    }

    //update ticket

    @Transactional
    public Ticket updateTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    // get ticket logic
    public Ticket getTicket(Long ticketId) {
        return ticketRepository.findById(ticketId).orElse(null);
    }

    //public Ticket getTicketByEmailId(String emailid) {



    //get ticket by username
    public Ticket getTicketByEmailId(String username) {
        return ticketRepository.findByEmail(username).orElse(null);
    }


}
