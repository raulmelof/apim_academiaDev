package com.academiadev.controller;

import java.util.Optional;
import com.academiadev.dto.StudentReportDTO;
import com.academiadev.model.Student;
import com.academiadev.service.ReportService;

public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    public void generateFullReport() {
        System.out.println("\n--- INÍCIO DO RELATÓRIO COMPLETO DA PLATAFORMA ---");

        System.out.println("\n[1] Instrutores únicos de cursos ativos:");
        reportService.findUniqueInstructorsOfActiveCourses()
            .forEach(instructor -> System.out.println("- " + instructor));

        System.out.println("\n[2] Alunos agrupados por plano:");
        reportService.groupStudentsBySubscriptionPlan().forEach((plan, students) -> {
            System.out.println("Plano: " + plan);
            students.forEach(student -> System.out.println("  - " + student.getName() + " (" + student.getEmail() + ")"));
        });
        
        System.out.println("\n[3] Média geral de progresso na plataforma:");
        reportService.calculateAverageProgress().ifPresentOrElse(
            avg -> System.out.printf("A média é de: %.2f%%\n", avg),
            () -> System.out.println("Nenhum progresso registrado para calcular a média.")
        );

        System.out.println("\n[4] Aluno com maior número de matrículas:");
        Optional<Student> studentOpt = reportService.findStudentWithMostEnrollments();
        studentOpt.ifPresentOrElse(
            student -> {
                StudentReportDTO dto = new StudentReportDTO(
                    student.getName(), 
                    student.getEmail(), 
                    student.getEnrollments().size()
                );
                System.out.println("Aluno: " + dto.name() + " | Matrículas: " + dto.enrollmentCount());
            },
            () -> System.out.println("Nenhum aluno encontrado.")
        );

        System.out.println("\n--- FIM DO RELATÓRIO ---");
    }
}