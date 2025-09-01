package com.academiadev.controller;

import java.util.Optional;
import com.academiadev.dto.SupportTicketDTO;
import com.academiadev.model.SupportTicket;
import com.academiadev.service.SupportTicketService;

public class SupportTicketController {

    private final SupportTicketService ticketService;

    public SupportTicketController(SupportTicketService ticketService) {
        this.ticketService = ticketService;
    }

    public void create(String title, String message, String authorEmail) {
        try {
            ticketService.createTicket(title, message, authorEmail);
            System.out.println("Ticket de suporte criado com sucesso!");
        } catch (Exception e) {
            System.err.println("Erro ao criar ticket: " + e.getMessage());
        }
    }

    public void processNext() {
        Optional<SupportTicket> ticketOptional = ticketService.processNextTicket();

        if (ticketOptional.isPresent()) {
            SupportTicket ticket = ticketOptional.get();
            SupportTicketDTO ticketDTO = new SupportTicketDTO(
                ticket.getTitle(), 
                ticket.getMessage(),
                ticket.getAuthor().getEmail()
            );

            System.out.println("--- Atendendo Próximo Ticket ---");
            System.out.println("Título: " + ticketDTO.title());
            System.out.println("Autor: " + ticketDTO.authorEmail());
            System.out.println("Mensagem: " + ticketDTO.message());
            System.out.println("---------------------------------");
        } else {
            System.out.println("Não há tickets na fila para atender.");
        }
    }
}