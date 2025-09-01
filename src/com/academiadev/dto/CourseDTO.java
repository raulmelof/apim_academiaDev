package com.academiadev.dto;

public record CourseDTO(
    String title,
    String instructorName,
    int durationInHours,
    String difficultyLevel
) {}