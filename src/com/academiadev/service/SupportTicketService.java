package com.academiadev.service;

import java.util.Optional;
import com.academiadev.model.SupportTicket;
import com.academiadev.model.Users;
import com.academiadev.repository.SupportTicketRepository;
import com.academiadev.repository.UserRepository;

public class SupportTicketService {

    private final SupportTicketRepository ticketRepository;
    private final UserRepository userRepository;

    public SupportTicketService(SupportTicketRepository ticketRepository, UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }

    public void createTicket(String title, String message, String authorEmail) throws Exception {
        Users author = userRepository.findByEmail(authorEmail)
                .orElseThrow(() -> new Exception("Usuário autor do ticket não encontrado."));
        
        SupportTicket newTicket = new SupportTicket(title, message, author);
        ticketRepository.addTicket(newTicket);
    }

    public Optional<SupportTicket> processNextTicket() {
        return ticketRepository.processNextTicket();
    }
}