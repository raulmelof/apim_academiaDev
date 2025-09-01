// src/com/academiadev/service/ReportService.java
package com.academiadev.service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.stream.Collectors;

import com.academiadev.model.Courses;
import com.academiadev.model.Student;
import com.academiadev.model.Users;
import com.academiadev.model.enums.CourseStatus;
import com.academiadev.model.enums.DifficultyLevel;
import com.academiadev.repository.CourseRepository;
import com.academiadev.repository.UserRepository;

public class ReportService {

    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public ReportService(CourseRepository courseRepository, UserRepository userRepository) {
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
    }

    public List<Courses> findCoursesByDifficulty(DifficultyLevel level) {
        return courseRepository.findAll().stream()
                .filter(course -> course.getDifficultyLevel() == level)
                .sorted(Comparator.comparing(Courses::getTitle))
                .collect(Collectors.toList());
    }

    public Set<String> findUniqueInstructorsOfActiveCourses() {
        return courseRepository.findAll().stream()
                .filter(course -> course.getStatus() == CourseStatus.ACTIVE)
                .map(Courses::getInstructorName)
                .collect(Collectors.toSet());
    }

    public Map<String, List<Student>> groupStudentsBySubscriptionPlan() {
        return userRepository.findAll().stream()
                .filter(user -> user instanceof Student)
                .map(user -> (Student) user)
                .collect(Collectors.groupingBy(student -> student.getSubscriptionPlan().getClass().getSimpleName()));
    }

    public OptionalDouble calculateAverageProgress() {
        return userRepository.findAll().stream()
                .filter(user -> user instanceof Student)
                .map(user -> (Student) user)
                .flatMap(student -> student.getEnrollments().stream())
                .mapToDouble(enrollment -> enrollment.getProgress())
                .average();
    }

    public Optional<Student> findStudentWithMostEnrollments() {
        return userRepository.findAll().stream()
                .filter(user -> user instanceof Student)
                .map(user -> (Student) user)
                .max(Comparator.comparingInt(student -> student.getEnrollments().size()));
    }
}