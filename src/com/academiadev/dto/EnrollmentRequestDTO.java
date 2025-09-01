package com.academiadev.dto;

public record EnrollmentRequestDTO(
    String studentEmail,
    String courseTitle
) {}