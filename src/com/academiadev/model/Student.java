package com.academiadev.model;

import java.util.ArrayList;
import java.util.List;

public class Student extends Users {
    private SubscriptionPlans subscriptionPlan;
    private List<Enrollments> enrollments;

    public Student(String name, String email, SubscriptionPlans subscriptionPlan) {
        super(name, email);
        this.subscriptionPlan = subscriptionPlan;
        this.enrollments = new ArrayList<>();
    }

    // fiz o getters e setters de todos assim pra ficar mais compacto
    public SubscriptionPlans getSubscriptionPlan() { return subscriptionPlan; }
    public void setSubscriptionPlan(SubscriptionPlans subscriptionPlan) { this.subscriptionPlan = subscriptionPlan; }
    public List<Enrollments> getEnrollments() { return enrollments; }
    public void setEnrollments(List<Enrollments> enrollments) { this.enrollments = enrollments; }
}