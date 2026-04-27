package com.example.bankapp.service;

import com.example.bankapp.entity.TransactionRecord;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface TransactionRecordService {

    ResponseEntity<TransactionRecord> addTransaction(TransactionRecord transactionRecord);

    ResponseEntity<TransactionRecord> getTransactionById(Long transactionId);

    ResponseEntity<List<TransactionRecord>> getTransactionsByCustomerId(Long customerId);

    ResponseEntity<String> deleteTransaction(Long transactionId);

    ResponseEntity<Double> getTotalExpense(Long customerId);

    ResponseEntity<Double> getNetSaving(Long customerId);

    ResponseEntity<Double> getExpenseByCategory(Long customerId, String type);
}