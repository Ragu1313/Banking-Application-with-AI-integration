// ExpenseRecordService.java
package com.example.bankapp.service;

import com.example.bankapp.entity.ExpenseRecord;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ExpenseRecordService {

    ResponseEntity<ExpenseRecord> addExpense(ExpenseRecord expenseRecord);

    ResponseEntity<List<ExpenseRecord>> getExpensesByCustomerId(Long customerId);

    ResponseEntity<ExpenseRecord> updateExpense(Long expenseId, ExpenseRecord expenseRecord);

    ResponseEntity<String> deleteExpense(Long expenseId);

    ResponseEntity<Double> getTotalMonthlyExpense(Long customerId);
}