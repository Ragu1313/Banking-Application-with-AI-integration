package com.example.bankapp.controller;

import com.example.bankapp.entity.Customer;
import com.example.bankapp.entity.TransactionRecord;
import com.example.bankapp.service.GrokService;
import com.example.bankapp.service.TransactionRecordService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/aiAPI")
public class AiRecommendationController {

    private final GrokService grokService;
    private final TransactionRecordService transactionRecordService;

    public AiRecommendationController(
            GrokService grokService,
            TransactionRecordService transactionRecordService) {

        this.grokService = grokService;
        this.transactionRecordService = transactionRecordService;
    }

    @GetMapping("/loan-advice")
    public String getLoanAdvice(
            @RequestParam double interest,
            HttpSession session, Model model) {

        Customer customer =
                (Customer) session.getAttribute("customer");

        if (customer == null) {
            return "Please login first.";
        }

        Long customerId = customer.getCustomerId();

        ResponseEntity<List<TransactionRecord>> response =
                transactionRecordService.getTransactionsByCustomerId(customerId);

        List<TransactionRecord> transactions = response.getBody();

        StringBuilder history = new StringBuilder();

        if (transactions != null) {

            for (TransactionRecord t : transactions) {

                history.append("Date: ")
                        .append(t.getTransactionDate())
                        .append(", Type: ")
                        .append(t.getTransactionType())
                        .append(", Amount: ")
                        .append(t.getAmount())
                        .append(", Description: ")
                        .append(t.getDescription())
                        .append("\n");
            }
        }

        String prompt =
                "You are an expert personal loan advisor. " +
                        "Analyze the user's balance, spending pattern, and transaction history. " +
                        "Based on repayment ability, suggest only a safe loan amount the user can manage comfortably. " +
                        "Consider Interest Rate: " + interest + "%.\n\n" +

                        "Current Balance: ₹" + customer.getBalance() + "\n\n" +

                        "Transaction History:\n" + history + "\n\n" +

                        "Give only 4 short clear points in simple language:\n" +
                        "1. Safe Loan Amount\n" +
                        "2. Monthly EMI User Can Manage\n" +
                        "3. Risk Level (Low / Medium / High)\n" +
                        "4. One smart repayment tip\n\n" +

                        "Do not give headings, do not explain too much, keep response short.";

        String aiResponse =
                grokService.askGrok(prompt);

        model.addAttribute("aiResult", aiResponse);

        return "aiRecommendation";
    }

    @GetMapping("/cardsTips")
    public String getCardAdvice(HttpSession session,Model model) {

        Customer customer =
                (Customer) session.getAttribute("customer");

        if (customer == null) {
            return "Please login first.";
        }

        Long customerId = customer.getCustomerId();

        ResponseEntity<List<TransactionRecord>> response =
                transactionRecordService.getTransactionsByCustomerId(customerId);

        List<TransactionRecord> transactions = response.getBody();

        StringBuilder history = new StringBuilder();

        if (transactions != null) {

            for (TransactionRecord t : transactions) {

                history.append("Type: ")
                        .append(t.getTransactionType())
                        .append(", Amount: ")
                        .append(t.getAmount())
                        .append(", Payment Mode: ")
                        .append(t.getPaymentMode())
                        .append(", Date: ")
                        .append(t.getTransactionDate())
                        .append("\n");
            }
        }

        String prompt =
                "Give only 4 short personalized financial suggestions based on transaction history. " +
                        "Each suggestion in one line only. No headings. No explanation.\n\n" +
                        history;

        String aiResponse =
                grokService.askGrok(prompt);

        model.addAttribute("aiResult", aiResponse);

        return "aiRecommendation";
    }

    @GetMapping("/interest")
    public String getInterest(){
        return  "interest";
    }

}