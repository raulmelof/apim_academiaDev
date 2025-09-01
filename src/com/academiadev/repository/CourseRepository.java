package com.academiadev.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.academiadev.model.Courses;

public class CourseRepository {

    private final Map<String, Courses> database = new HashMap<>();

    public void save(Courses course) {
        database.put(course.getTitle(), course);
    }

    public Optional<Courses> findByTitle(String title) {
        return Optional.ofNullable(database.get(title));
    }

    public List<Courses> findAll() {
        return new ArrayList<>(database.values());
    }
}