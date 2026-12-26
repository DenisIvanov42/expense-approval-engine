package com.example.demo.service;

import com.example.demo.dto.AuditLogResponse;
import com.example.demo.dto.CreateExpenseRequest;
import com.example.demo.dto.ExpenseResponse;
import com.example.demo.dto.UpdateExpenseStatusRequest;
import com.example.demo.exception.InvalidStateTransitionException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Expense;
import com.example.demo.model.ExpenseAuditLog;
import com.example.demo.model.ExpenseStatus;
import com.example.demo.repository.ExpenseAuditLogRepository;
import com.example.demo.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final ExpenseAuditLogRepository auditLogRepository;

    @Transactional
    public ExpenseResponse createExpense(CreateExpenseRequest request) {
        Expense expense = Expense.builder()
                .title(request.title())
                .description(request.description())
                .amount(request.amount())
                .employeeEmail(request.employeeEmail())
                .status(ExpenseStatus.SUBMITTED)
                .build();

        Expense saved = expenseRepository.save(expense);

        ExpenseAuditLog auditLog = ExpenseAuditLog.builder()
                .expense(saved)
                .previousStatus(null)
                .newStatus(ExpenseStatus.SUBMITTED)
                .changedBy(request.employeeEmail())
                .comment("Expense submitted")
                .build();
        auditLogRepository.save(auditLog);

        return ExpenseResponse.fromEntity(saved);
    }

    @Transactional(readOnly = true)
    public ExpenseResponse getExpenseById(Long id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + id));
        return ExpenseResponse.fromEntity(expense);
    }

    @Transactional(readOnly = true)
    public List<ExpenseResponse> getAllExpenses() {
        return expenseRepository.findAll().stream()
                .map(ExpenseResponse::fromEntity)
                .toList();
    }

    @Transactional
    public ExpenseResponse updateExpenseStatus(Long id, UpdateExpenseStatusRequest request) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + id));

        ExpenseStatus previousStatus = expense.getStatus();
        ExpenseStatus targetStatus = request.status();

        if (!previousStatus.canTransitionTo(targetStatus)) {
            throw new InvalidStateTransitionException(
                String.format("Cannot transition expense from %s to %s", previousStatus, targetStatus)
            );
        }

        expense.setStatus(targetStatus);
        Expense updated = expenseRepository.save(expense);

        ExpenseAuditLog auditLog = ExpenseAuditLog.builder()
                .expense(updated)
                .previousStatus(previousStatus)
                .newStatus(targetStatus)
                .changedBy(request.changedBy())
                .comment(request.comment())
                .build();
        auditLogRepository.save(auditLog);

        return ExpenseResponse.fromEntity(updated);
    }

    @Transactional(readOnly = true)
    public List<AuditLogResponse> getAuditLogsForExpense(Long id) {
        if (!expenseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Expense not found with id: " + id);
        }

        return auditLogRepository.findByExpenseIdOrderByTimestampDesc(id).stream()
                .map(AuditLogResponse::fromEntity)
                .toList();
    }
}