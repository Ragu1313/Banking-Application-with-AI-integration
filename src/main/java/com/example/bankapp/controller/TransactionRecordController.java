package com.example.bankapp.controller;

import com.example.bankapp.entity.Customer;
import com.example.bankapp.entity.TransactionRecord;
import com.example.bankapp.repo.CustomerRepo;
import com.example.bankapp.service.TransactionRecordService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/transaction")
public class TransactionRecordController {

    @Autowired
    private CustomerRepo customerRepo;

    private final TransactionRecordService transactionRecordService;

    public TransactionRecordController(TransactionRecordService transactionRecordService) {
        this.transactionRecordService = transactionRecordService;
    }

    @GetMapping("/sendMoney")
    public String addPage() {
        return "sendMoney";
    }

    @PostMapping("/add")
    public String addTransaction(
            @ModelAttribute TransactionRecord transactionRecord,
            HttpSession session,
            Model model) {

        Customer sessionCustomer =
                (Customer) session.getAttribute("customer");

        transactionRecord.setFromCustomer(sessionCustomer);

        ResponseEntity<TransactionRecord> response =
                transactionRecordService.addTransaction(transactionRecord);

        TransactionRecord savedTransaction = response.getBody();

        Customer updated =
                customerRepo.findById(sessionCustomer.getCustomerId())
                        .orElse(sessionCustomer);

        session.setAttribute("customer", updated);

        model.addAttribute("transaction", savedTransaction);
        model.addAttribute("customer", updated);

        return "successful";
    }

    @GetMapping("/{transactionId}")
    public String getTransactionById(
            @PathVariable Long transactionId,
            Model model) {

        ResponseEntity<TransactionRecord> response =
                transactionRecordService.getTransactionById(transactionId);

        model.addAttribute("transaction", response.getBody());

        return "transactionHistory";
    }

    @GetMapping("/customer")
    public String getTransactionsByCustomerId(
            Model model,HttpSession session) {

        Customer customer =(Customer) session.getAttribute("customer");
        long customerId = customer.getCustomerId();
        ResponseEntity<List<TransactionRecord>> response =
                transactionRecordService.getTransactionsByCustomerId(customerId);

        model.addAttribute("transactions", response.getBody());
        model.addAttribute("customerId", customerId);

        return "transactionHistory";
    }

    @DeleteMapping("/delete/{transactionId}")
    public String  deleteTransaction(
            @PathVariable Long transactionId) {

        ResponseEntity<String> response =  transactionRecordService.deleteTransaction(transactionId);
        return response.getBody();
    }

    @GetMapping("/expense/{customerId}")
    public Double  getTotalExpense(
            @PathVariable Long customerId) {

        ResponseEntity<Double> response =  transactionRecordService.getTotalExpense(customerId);
        return response.getBody();
    }

    @GetMapping("/saving/{customerId}")
    public Double  getNetSaving(
            @PathVariable Long customerId) {

        ResponseEntity<Double> response = transactionRecordService.getNetSaving(customerId);
        return response.getBody();
    }

    @GetMapping("/category/{customerId}/{type}")
    public Double  getExpenseByCategory(
            @PathVariable Long customerId,
            @PathVariable String type) {

        ResponseEntity<Double> response =  transactionRecordService.getExpenseByCategory(customerId, type);
        return response.getBody();
    }
}