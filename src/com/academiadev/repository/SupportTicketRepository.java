package com.academiadev.repository;

import java.util.LinkedList;
import java.util.Optional;
import java.util.Queue;

import com.academiadev.model.SupportTicket;

public class SupportTicketRepository {

    private final Queue<SupportTicket> ticketQueue = new LinkedList<>();

    public void addTicket(SupportTicket ticket) {
        ticketQueue.offer(ticket);
    }

    public Optional<SupportTicket> processNextTicket() {
        return Optional.ofNullable(ticketQueue.poll());
    }

    public boolean isEmpty() {
        return ticketQueue.isEmpty();
    }
}