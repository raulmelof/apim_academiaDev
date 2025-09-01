package com.academiadev.service;

import com.academiadev.model.Courses;
import com.academiadev.model.enums.CourseStatus;
import com.academiadev.repository.CourseRepository;

public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public void changeCourseStatus(String courseTitle, CourseStatus newStatus) throws Exception {
        Courses course = courseRepository.findByTitle(courseTitle)
                .orElseThrow(() -> new Exception("Curso '" + courseTitle + "' não encontrado."));
        
        course.setStatus(newStatus);
    }
}