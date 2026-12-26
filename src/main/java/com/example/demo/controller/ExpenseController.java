package com.example.demo.controller;

import com.example.demo.dto.AuditLogResponse;
import com.example.demo.dto.CreateExpenseRequest;
import com.example.demo.dto.ExpenseResponse;
import com.example.demo.dto.UpdateExpenseStatusRequest;
import com.example.demo.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<ExpenseResponse> createExpense(@Valid @RequestBody CreateExpenseRequest request) {
        ExpenseResponse createdExpense = expenseService.createExpense(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdExpense);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponse> getExpenseById(@PathVariable Long id) {
        ExpenseResponse expense = expenseService.getExpenseById(id);
        return ResponseEntity.ok(expense);
    }

    @GetMapping
    public ResponseEntity<List<ExpenseResponse>> getAllExpenses() {
        List<ExpenseResponse> expenses = expenseService.getAllExpenses();
        return ResponseEntity.ok(expenses);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ExpenseResponse> updateExpenseStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateExpenseStatusRequest request) {
        ExpenseResponse updated = expenseService.updateExpenseStatus(id, request);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}/audit")
    public ResponseEntity<List<AuditLogResponse>> getAuditLogs(@PathVariable Long id) {
        List<AuditLogResponse> logs = expenseService.getAuditLogsForExpense(id);
        return ResponseEntity.ok(logs);
    }
}