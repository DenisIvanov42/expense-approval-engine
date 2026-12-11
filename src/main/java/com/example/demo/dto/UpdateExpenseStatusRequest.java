package com.example.demo.dto;

import com.example.demo.model.ExpenseStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateExpenseStatusRequest(
    @NotNull(message = "Target status is required")
    ExpenseStatus status
) {}