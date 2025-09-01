package com.academiadev.model;

public class Enrollments {
    private Student student;
    private Courses course;
    private double progress;

    public Enrollments(Student student, Courses course) {
        this.student = student;
        this.course = course;
        this.progress = 0.0; // Progresso sempre começa em 0
    }

    // fiz o getters e setters de todos assim pra ficar mais compacto
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Courses getCourse() { return course; }
    public void setCourse(Courses course) { this.course = course; }
    public double getProgress() { return progress; }
    public void setProgress(double progress) { this.progress = progress; }
}