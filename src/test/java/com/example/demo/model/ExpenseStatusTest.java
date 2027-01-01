package com.example.demo.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExpenseStatusTest {

    @Test
    @DisplayName("Should allow valid sequential approval workflow transitions")
    void shouldAllowValidForwardTransitions() {
        assertAll(
            () -> assertTrue(ExpenseStatus.DRAFT.canTransitionTo(ExpenseStatus.SUBMITTED)),
            () -> assertTrue(ExpenseStatus.SUBMITTED.canTransitionTo(ExpenseStatus.MANAGER_APPROVED)),
            () -> assertTrue(ExpenseStatus.MANAGER_APPROVED.canTransitionTo(ExpenseStatus.FINANCE_APPROVED)),
            () -> assertTrue(ExpenseStatus.FINANCE_APPROVED.canTransitionTo(ExpenseStatus.PAID))
        );
    }

    @Test
    @DisplayName("Should allow rejection from active review stages")
    void shouldAllowRejectionFromReviewStages() {
        assertAll(
            () -> assertTrue(ExpenseStatus.SUBMITTED.canTransitionTo(ExpenseStatus.REJECTED)),
            () -> assertTrue(ExpenseStatus.MANAGER_APPROVED.canTransitionTo(ExpenseStatus.REJECTED))
        );
    }

    @Test
    @DisplayName("Should prevent skipping approval stages")
    void shouldPreventSkippingStages() {
        assertAll(
            () -> assertFalse(ExpenseStatus.DRAFT.canTransitionTo(ExpenseStatus.MANAGER_APPROVED)),
            () -> assertFalse(ExpenseStatus.DRAFT.canTransitionTo(ExpenseStatus.PAID)),
            () -> assertFalse(ExpenseStatus.SUBMITTED.canTransitionTo(ExpenseStatus.FINANCE_APPROVED)),
            () -> assertFalse(ExpenseStatus.SUBMITTED.canTransitionTo(ExpenseStatus.PAID)),
            () -> assertFalse(ExpenseStatus.MANAGER_APPROVED.canTransitionTo(ExpenseStatus.PAID))
        );
    }

    @Test
    @DisplayName("Should prevent any transition out of terminal states (PAID or REJECTED)")
    void shouldBlockTransitionsFromTerminalStates() {
        for (ExpenseStatus target : ExpenseStatus.values()) {
            assertFalse(ExpenseStatus.PAID.canTransitionTo(target),
                "PAID should not transition to " + target);
            assertFalse(ExpenseStatus.REJECTED.canTransitionTo(target),
                "REJECTED should not transition to " + target);
        }
    }
}