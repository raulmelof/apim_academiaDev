package com.academiadev.service;

import com.academiadev.exception.EnrollmentException;
import com.academiadev.model.Courses;
import com.academiadev.model.Enrollments;
import com.academiadev.model.Student;
import com.academiadev.model.enums.CourseStatus;
import com.academiadev.repository.CourseRepository;
import com.academiadev.repository.UserRepository;

public class EnrollmentService {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(UserRepository userRepository, CourseRepository courseRepository) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    public void enrollStudent(String studentEmail, String courseTitle) throws EnrollmentException {
        Student student = (Student) userRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new EnrollmentException("Aluno com email '" + studentEmail + "' não encontrado."));

        Courses course = courseRepository.findByTitle(courseTitle)
                .orElseThrow(() -> new EnrollmentException("Curso com título '" + courseTitle + "' não encontrado."));

        if (course.getStatus() == CourseStatus.INACTIVE) {
            throw new EnrollmentException("Não é possível se matricular em um curso inativo.");
        }

        boolean alreadyEnrolled = student.getEnrollments().stream()
                .anyMatch(enrollment -> enrollment.getCourse().getTitle().equals(courseTitle));
        if (alreadyEnrolled) {
            throw new EnrollmentException("Aluno já está matriculado neste curso.");
        }

        int currentEnrollmentCount = student.getEnrollments().size();
        if (!student.getSubscriptionPlan().canEnroll(currentEnrollmentCount)) {
            throw new EnrollmentException("Seu plano de assinatura não permite mais matrículas.");
        }

        Enrollments newEnrollment = new Enrollments(student, course);
        student.getEnrollments().add(newEnrollment);
    }
}