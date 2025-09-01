package com.academiadev.dto;

public record SupportTicketDTO(
    String title,
    String message,
    String authorEmail
) {}