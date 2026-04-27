package com.example.bankapp.serviceImp;

import com.example.bankapp.entity.Customer;
import com.example.bankapp.entity.TransactionRecord;
import com.example.bankapp.entity.TransactionType;
import com.example.bankapp.repo.CustomerRepo;
import com.example.bankapp.repo.TransactionRecordRepo;
import com.example.bankapp.service.TransactionRecordService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionRecordServiceImp implements TransactionRecordService {

    private final TransactionRecordRepo transactionRecordRepo;
    private final CustomerRepo customerRepo;

    public TransactionRecordServiceImp(
            TransactionRecordRepo transactionRecordRepo,
            CustomerRepo customerRepo) {

        this.transactionRecordRepo = transactionRecordRepo;
        this.customerRepo = customerRepo;
    }

    @Override
    @Transactional
    public ResponseEntity<TransactionRecord> addTransaction(
            TransactionRecord transactionRecord) {

        Long fromId = transactionRecord.getFromCustomer().getCustomerId();
        Long toId = transactionRecord.getToCustomer().getCustomerId();

        Customer fromCustomer = customerRepo.findById(fromId).orElse(null);
        Customer toCustomer = customerRepo.findById(toId).orElse(null);

        if (fromCustomer == null || toCustomer == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        Double amount = transactionRecord.getAmount();

        if (fromCustomer.getBalance() < amount) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        // deduct sender
        fromCustomer.setBalance(fromCustomer.getBalance() - amount);

        // add receiver
        toCustomer.setBalance(toCustomer.getBalance() + amount);

        customerRepo.save(fromCustomer);
        customerRepo.save(toCustomer);

        transactionRecord.setFromCustomer(fromCustomer);
        transactionRecord.setToCustomer(toCustomer);

        TransactionRecord saved =
                transactionRecordRepo.save(transactionRecord);

        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<TransactionRecord> getTransactionById(
            Long transactionId) {

        return transactionRecordRepo.findById(transactionId)
                .map(data -> new ResponseEntity<>(data, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Override
    public ResponseEntity<List<TransactionRecord>> getTransactionsByCustomerId(
            Long customerId) {

        List<TransactionRecord> list =
                transactionRecordRepo.findAll()
                        .stream()
                        .filter(t ->
                                (t.getFromCustomer() != null &&
                                        t.getFromCustomer().getCustomerId().equals(customerId))
                                        ||
                                        (t.getToCustomer() != null &&
                                                t.getToCustomer().getCustomerId().equals(customerId))
                        )
                        .collect(Collectors.toList());

        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<String> deleteTransaction(Long transactionId) {

        if (transactionRecordRepo.existsById(transactionId)) {

            transactionRecordRepo.deleteById(transactionId);

            return new ResponseEntity<>(
                    "Transaction Deleted Successfully",
                    HttpStatus.OK
            );
        }

        return new ResponseEntity<>(
                "Transaction Not Found",
                HttpStatus.NOT_FOUND
        );
    }

    @Override
    public ResponseEntity<Double> getTotalExpense(Long customerId) {

        double total =
                transactionRecordRepo.findAll()
                        .stream()
                        .filter(t -> t.getFromCustomer() != null)
                        .filter(t -> t.getFromCustomer()
                                .getCustomerId()
                                .equals(customerId))
                        .filter(t -> t.getTransactionType() != null)
                        .mapToDouble(TransactionRecord::getAmount)
                        .sum();

        return new ResponseEntity<>(total, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Double> getNetSaving(Long customerId) {

        double totalExpense = getTotalExpense(customerId).getBody();

        return new ResponseEntity<>(0 - totalExpense, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Double> getExpenseByCategory(
            Long customerId,
            String type) {

        TransactionType transactionType =
                TransactionType.valueOf(type.toUpperCase());

        double total =
                transactionRecordRepo.findAll()
                        .stream()
                        .filter(t -> t.getFromCustomer() != null)
                        .filter(t -> t.getFromCustomer()
                                .getCustomerId()
                                .equals(customerId))
                        .filter(t -> t.getTransactionType() == transactionType)
                        .mapToDouble(TransactionRecord::getAmount)
                        .sum();

        return new ResponseEntity<>(total, HttpStatus.OK);
    }
}