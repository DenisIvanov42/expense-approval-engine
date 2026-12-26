package com.example.demo.dto;

import com.example.demo.model.ExpenseAuditLog;
import com.example.demo.model.ExpenseStatus;

import java.time.LocalDateTime;

public record AuditLogResponse(
    Long id,
    Long expenseId,
    ExpenseStatus previousStatus,
    ExpenseStatus newStatus,
    String changedBy,
    String comment,
    LocalDateTime timestamp
) {
    public static AuditLogResponse fromEntity(ExpenseAuditLog log) {
        return new AuditLogResponse(
            log.getId(),
            log.getExpense().getId(),
            log.getPreviousStatus(),
            log.getNewStatus(),
            log.getChangedBy(),
            log.getComment(),
            log.getTimestamp()
        );
    }
}