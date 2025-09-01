package com.academiadev.model;

public interface SubscriptionPlans {
    boolean canEnroll(int currentEnrollmentCount);
}