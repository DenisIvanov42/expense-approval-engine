package com.example.demo.service;

import com.example.demo.dto.CreateExpenseRequest;
import com.example.demo.dto.ExpenseResponse;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Expense;
import com.example.demo.model.ExpenseStatus;
import com.example.demo.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.exception.InvalidStateTransitionException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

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
    public ExpenseResponse updateExpenseStatus(Long id, ExpenseStatus targetStatus) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + id));

        if (!expense.getStatus().canTransitionTo(targetStatus)) {
            throw new InvalidStateTransitionException(
                String.format("Cannot transition expense from %s to %s", expense.getStatus(), targetStatus)
            );
        }

        expense.setStatus(targetStatus);
        Expense updated = expenseRepository.save(expense);
        return ExpenseResponse.fromEntity(updated);
    }
    
    @Transactional
    public ExpenseResponse updateExpenseStatus(Long id, ExpenseStatus targetStatus) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + id));

        if (!expense.getStatus().canTransitionTo(targetStatus)) {
            throw new InvalidStateTransitionException(
                String.format("Cannot transition expense from %s to %s", expense.getStatus(), targetStatus)
            );
        }

        expense.setStatus(targetStatus);
        Expense updated = expenseRepository.save(expense);
        return ExpenseResponse.fromEntity(updated);
    }
}