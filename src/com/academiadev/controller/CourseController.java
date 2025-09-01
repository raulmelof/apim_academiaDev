// src/com/academiadev/controller/CourseController.java
package com.academiadev.controller;

import java.util.List;
import java.util.stream.Collectors;

import com.academiadev.dto.CourseDTO;
import com.academiadev.model.Courses;
import com.academiadev.model.enums.CourseStatus;
import com.academiadev.repository.CourseRepository;
import com.academiadev.service.CourseService;

public class CourseController {

    private final CourseService courseService;
    private final CourseRepository courseRepository;

    public CourseController(CourseService courseService, CourseRepository courseRepository) {
        this.courseService = courseService;
        this.courseRepository = courseRepository;
    }

    public void changeStatus(String title, CourseStatus status) {
        try {
            courseService.changeCourseStatus(title, status);
            System.out.println("Status do curso '" + title + "' alterado com sucesso!");
        } catch (Exception e) {
            System.err.println("Erro ao alterar status do curso: " + e.getMessage());
        }
    }

    public List<CourseDTO> findActiveCourses() {
        List<Courses> activeCourses = courseRepository.findAll().stream()
                .filter(course -> course.getStatus() == CourseStatus.ACTIVE)
                .collect(Collectors.toList());
        
        return activeCourses.stream()
                .map(course -> new CourseDTO(
                        course.getTitle(),
                        course.getInstructorName(),
                        course.getDurationInHours(),
                        course.getDifficultyLevel().toString()))
                .collect(Collectors.toList());
    }
}