package com.example.demo.dto;

import com.example.demo.model.ExpenseStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateExpenseStatusRequest(
    @NotNull(message = "Target status is required")
    ExpenseStatus status,

    @NotBlank(message = "Reviewer email is required")
    String changedBy,

    @Size(max = 500, message = "Comment cannot exceed 500 characters")
    String comment
) {}