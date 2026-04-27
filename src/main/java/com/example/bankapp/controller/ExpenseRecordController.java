// ExpenseRecordController.java
package com.example.bankapp.controller;

import com.example.bankapp.entity.ExpenseRecord;
import com.example.bankapp.service.ExpenseRecordService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expense")
public class ExpenseRecordController {

    private final ExpenseRecordService expenseRecordService;

    public ExpenseRecordController(ExpenseRecordService expenseRecordService) {
        this.expenseRecordService = expenseRecordService;
    }

    @PostMapping("/add")
    public ResponseEntity<ExpenseRecord> addExpense(
            @Valid @RequestBody ExpenseRecord expenseRecord) {

        return expenseRecordService.addExpense(expenseRecord);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<ExpenseRecord>> getExpensesByCustomerId(
            @PathVariable Long customerId) {

        return expenseRecordService.getExpensesByCustomerId(customerId);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ExpenseRecord> updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody ExpenseRecord expenseRecord) {

        return expenseRecordService.updateExpense(id, expenseRecord);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteExpense(
            @PathVariable Long id) {

        return expenseRecordService.deleteExpense(id);
    }

    @GetMapping("/monthly-total/{customerId}")
    public ResponseEntity<Double> getTotalMonthlyExpense(
            @PathVariable Long customerId) {

        return expenseRecordService.getTotalMonthlyExpense(customerId);
    }

}