// src/com/academiadev/view/InitialData.java
package com.academiadev.view;

import com.academiadev.model.*;
import com.academiadev.model.enums.DifficultyLevel;
import com.academiadev.model.enums.CourseStatus; // Importar o CourseStatus
import com.academiadev.repository.CourseRepository;
import com.academiadev.repository.UserRepository;

public class InitialData {

    public static void populate(UserRepository userRepository, CourseRepository courseRepository) {
        SubscriptionPlans basic = new BasicPlan();
        SubscriptionPlans premium = new PremiumPlan();

        Admin admin = new Admin("Admin da Silva", "admin@academiadev.com");
        Student student1 = new Student("Ana Julia", "ana@email.com", basic);
        Student student2 = new Student("Beto Carrero", "beto@email.com", premium);
        Student student3 = new Student("Carla Zambelli", "carla@email.com", basic);

        userRepository.save(admin);
        userRepository.save(student1);
        userRepository.save(student2);
        userRepository.save(student3);

        Courses javaCourse = new Courses("Java para Iniciantes", "...", "Professor Lang", 40, DifficultyLevel.BEGINNER);
        Courses springCourse = new Courses("Spring Boot Avancado", "...", "Professor Micronaut", 60, DifficultyLevel.ADVANCED);
        Courses pythonCourse = new Courses("Python para Analise de Dados", "...", "Professora Pandas", 50, DifficultyLevel.INTERMEDIATE);
        Courses sqlCourse = new Courses("SQL e Modelagem de Dados", "...", "Professora Join", 35, DifficultyLevel.BEGINNER);
        Courses reactCourse = new Courses("React - Construindo Interfaces Modernas", "...", "Professor Hooks", 45, DifficultyLevel.INTERMEDIATE);

        Courses inactiveCourse = new Courses("Algoritmos Antigos", "...", "Professor Dijkstra", 100, DifficultyLevel.BEGINNER);
        inactiveCourse.setStatus(CourseStatus.INACTIVE);

        courseRepository.save(javaCourse);
        courseRepository.save(springCourse);
        courseRepository.save(pythonCourse);
        courseRepository.save(sqlCourse);
        courseRepository.save(reactCourse);
        courseRepository.save(inactiveCourse);
        
        student2.getEnrollments().add(new Enrollments(student2, javaCourse));
    }
}