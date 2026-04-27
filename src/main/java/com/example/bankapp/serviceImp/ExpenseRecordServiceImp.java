// ExpenseRecordServiceImp.java
package com.example.bankapp.serviceImp;

import com.example.bankapp.entity.ExpenseRecord;
import com.example.bankapp.repo.ExpenseRecordRepo;
import com.example.bankapp.service.ExpenseRecordService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExpenseRecordServiceImp implements ExpenseRecordService {

    private final ExpenseRecordRepo expenseRecordRepo;

    public ExpenseRecordServiceImp(ExpenseRecordRepo expenseRecordRepo) {
        this.expenseRecordRepo = expenseRecordRepo;
    }

    @Override
    public ResponseEntity<ExpenseRecord> addExpense(ExpenseRecord expenseRecord) {

        ExpenseRecord savedExpense = expenseRecordRepo.save(expenseRecord);
        return new ResponseEntity<>(savedExpense, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<List<ExpenseRecord>> getExpensesByCustomerId(Long customerId) {

        List<ExpenseRecord> expenses = expenseRecordRepo.findAll()
                .stream()
                .filter(e -> e.getCustomer().getCustomerId().equals(customerId))
                .collect(Collectors.toList());

        return new ResponseEntity<>(expenses, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ExpenseRecord> updateExpense(Long expenseId, ExpenseRecord expenseRecord) {

        if (expenseRecordRepo.existsById(expenseId)) {
            expenseRecord.setExpenseId(expenseId);
            ExpenseRecord updatedExpense = expenseRecordRepo.save(expenseRecord);
            return new ResponseEntity<>(updatedExpense, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<String> deleteExpense(Long expenseId) {

        if (expenseRecordRepo.existsById(expenseId)) {
            expenseRecordRepo.deleteById(expenseId);
            return new ResponseEntity<>("Expense Deleted Successfully", HttpStatus.OK);
        }

        return new ResponseEntity<>("Expense Not Found", HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<Double> getTotalMonthlyExpense(Long customerId) {

        int month = LocalDate.now().getMonthValue();

        List<ExpenseRecord> expenses = expenseRecordRepo.findAll()
                .stream()
                .filter(e -> e.getCustomer().getCustomerId().equals(customerId))
                .filter(e -> e.getExpenseDate().getMonthValue() == month)
                .collect(Collectors.toList());

        double total = expenses.stream()
                .mapToDouble(ExpenseRecord::getAmount)
                .sum();

        return new ResponseEntity<>(total, HttpStatus.OK);
    }
}