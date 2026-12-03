package com.example.demo.model;

public enum ExpenseStatus {
    DRAFT,
    SUBMITTED,
    MANAGER_APPROVED,
    FINANCE_APPROVED,
    PAID,
    REJECTED;

    public boolean canTransitionTo(ExpenseStatus target) {
        return switch (this) {
            case DRAFT -> target == SUBMITTED;
            case SUBMITTED -> target == MANAGER_APPROVED || target == REJECTED;
            case MANAGER_APPROVED -> target == FINANCE_APPROVED || target == REJECTED;
            case FINANCE_APPROVED -> target == PAID;
            case PAID, REJECTED -> false; // Terminal states cannot move further
        };
    }
}