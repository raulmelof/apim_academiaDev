package com.academiadev.model;

public class PremiumPlan implements SubscriptionPlans {
    @Override
    public boolean canEnroll(int currentEnrollmentCount) {
        return true; // Sempre pode se matricular
    }
}