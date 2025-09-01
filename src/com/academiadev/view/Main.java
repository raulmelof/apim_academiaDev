package com.academiadev.view;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import com.academiadev.controller.*;
import com.academiadev.dto.EnrollmentRequestDTO;
import com.academiadev.model.*;
import com.academiadev.repository.*;
import com.academiadev.service.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
    
    private static final UserRepository userRepository = new UserRepository();
    private static final CourseRepository courseRepository = new CourseRepository();
    private static final SupportTicketRepository ticketRepository = new SupportTicketRepository();

    private static final EnrollmentService enrollmentService = new EnrollmentService(userRepository, courseRepository);
    private static final CourseService courseService = new CourseService(courseRepository);
    private static final SupportTicketService ticketService = new SupportTicketService(ticketRepository, userRepository);
    private static final ReportService reportService = new ReportService(courseRepository, userRepository);
    
    private static final EnrollmentController enrollmentController = new EnrollmentController(enrollmentService);
    private static final CourseController courseController = new CourseController(courseService, courseRepository);
    private static final SupportTicketController ticketController = new SupportTicketController(ticketService);
    private static final ReportController reportController = new ReportController(reportService);

    private static Users loggedInUser = null;

    public static void main(String[] args) {
        InitialData.populate(userRepository, courseRepository);

        runApplication();
    }

    private static void runApplication() {
        while (true) {
            if (loggedInUser == null) {
                showLoginMenu();
            } else if (loggedInUser instanceof Admin) {
                showAdminMenu();
            } else if (loggedInUser instanceof Student) {
                showStudentMenu();
            }
        }
    }

    private static void showLoginMenu() {
        System.out.println("\n--- BEM-VINDO À ACADEMIADEV ---");
        System.out.print("Digite seu e-mail para login (ou 'sair'): ");
        String email = scanner.nextLine();

        if ("sair".equalsIgnoreCase(email)) {
            System.out.println("Obrigado por usar a AcademiaDev!");
            System.exit(0);
        }

        userRepository.findByEmail(email).ifPresentOrElse(
            user -> {
                loggedInUser = user;
                System.out.println("Login bem-sucedido! Bem-vindo(a), " + user.getName());
            },
            () -> System.err.println("Usuário não encontrado.")
        );
    }

    private static void showAdminMenu() {
        System.out.println("\n--- MENU DO ADMINISTRADOR ---");
        System.out.println("1. Atender Ticket de Suporte");
        System.out.println("2. Gerar Relatório Completo");
        System.out.println("3. Mudar Status de um Curso");
        System.out.println("4. Logout");
        System.out.print("Escolha uma opção: ");
        
        int choice = Integer.parseInt(scanner.nextLine());
        switch (choice) {
            case 1 -> ticketController.processNext();
            case 2 -> reportController.generateFullReport();
            case 3 -> handleManageCourseStatus();
            case 4 -> loggedInUser = null;
            default -> System.err.println("Opção inválida.");
        }
    }

    private static void showStudentMenu() {
        System.out.println("\n--- MENU DO ALUNO ---");
        System.out.println("1. Listar Cursos Disponíveis");
        System.out.println("2. Matricular-se em um Curso");
        System.out.println("3. Abrir Ticket de Suporte");
        System.out.println("4. Ver Minhas Matrículas");
        System.out.println("5. Logout");
        System.out.print("Escolha uma opção: ");

        int choice = Integer.parseInt(scanner.nextLine());
        switch (choice) {
            case 1 -> handleListActiveCourses();
            case 2 -> handleEnrollInCourse();
            case 3 -> handleCreateSupportTicket();
            case 4 -> handleShowMyEnrollments();
            case 5 -> loggedInUser = null;
            default -> System.err.println("Opção inválida.");
        }
    }

    // --- Métodos de Ação ---

    private static void handleListActiveCourses() {
        System.out.println("\n--- Cursos Disponíveis ---");
        courseController.findActiveCourses().forEach(dto -> 
            System.out.printf("Título: %s | Instrutor: %s | Duração: %dh | Nível: %s\n",
                dto.title(), dto.instructorName(), dto.durationInHours(), dto.difficultyLevel())
        );
    }

    private static void handleEnrollInCourse() {
        System.out.print("Digite o título exato do curso para se matricular: ");
        String courseTitle = scanner.nextLine();
        EnrollmentRequestDTO request = new EnrollmentRequestDTO(loggedInUser.getEmail(), courseTitle);
        enrollmentController.enroll(request);
    }

    private static void handleCreateSupportTicket() {
        System.out.print("Título do ticket: ");
        String title = scanner.nextLine();
        System.out.print("Mensagem do ticket: ");
        String message = scanner.nextLine();
        ticketController.create(title, message, loggedInUser.getEmail());
    }

    private static void handleShowMyEnrollments() {
        System.out.println("\n--- Meus Cursos Matriculados ---");
        Student student = (Student) loggedInUser;
        if (student.getEnrollments().isEmpty()) {
            System.out.println("Você não está matriculado em nenhum curso.");
        } else {
            student.getEnrollments().forEach(e -> 
                System.out.printf("Curso: %s | Progresso: %.1f%%\n", e.getCourse().getTitle(), e.getProgress())
            );
        }
    }

    private static void handleManageCourseStatus() {
        System.out.print("Digite o título exato do curso para alterar o status: ");
        String title = scanner.nextLine();
        System.out.print("Digite o novo status (ACTIVE ou INACTIVE): ");
        String statusStr = scanner.nextLine().toUpperCase();
        try {
            com.academiadev.model.enums.CourseStatus newStatus = com.academiadev.model.enums.CourseStatus.valueOf(statusStr);
            courseController.changeStatus(title, newStatus);
        } catch (IllegalArgumentException e) {
            System.err.println("Status inválido. Use ACTIVE ou INACTIVE.");
        }
    }
}