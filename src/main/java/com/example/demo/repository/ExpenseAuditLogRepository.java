package com.example.demo.repository;

import com.example.demo.model.ExpenseAuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseAuditLogRepository extends JpaRepository<ExpenseAuditLog, Long> {

    List<ExpenseAuditLog> findByExpenseIdOrderByTimestampDesc(Long expenseId);
}