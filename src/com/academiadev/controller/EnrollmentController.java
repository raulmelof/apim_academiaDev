package com.academiadev.controller;

import com.academiadev.dto.EnrollmentRequestDTO;
import com.academiadev.service.EnrollmentService;

public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    public void enroll(EnrollmentRequestDTO request) {
        try {
            enrollmentService.enrollStudent(request.studentEmail(), request.courseTitle());
            System.out.println("Matrícula de '" + request.studentEmail() + "' no curso '" + request.courseTitle() + "' realizada com sucesso!");
        } catch (Exception e) {
            System.err.println("Falha na matrícula: " + e.getMessage());
        }
    }
}