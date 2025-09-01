package com.academiadev.dto;

public record StudentReportDTO(
    String name,
    String email,
    int enrollmentCount
) {}