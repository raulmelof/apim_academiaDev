package com.academiadev.model;

public class BasicPlan implements SubscriptionPlans {
    private static final int MAX_COURSES = 3;

    @Override
    public boolean canEnroll(int currentEnrollmentCount) {
        return currentEnrollmentCount < MAX_COURSES;
    }
}