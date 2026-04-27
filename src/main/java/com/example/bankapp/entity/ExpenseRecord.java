package com.example.bankapp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Entity
@Table(name = "expense_record")
public class ExpenseRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long expenseId;

    @NotNull(message = "Customer is required")
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @NotBlank(message = "Category is required")
    @Size(min = 3, max = 30, message = "Category must be between 3 and 30 characters")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "Category should contain only letters")
    private String category;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "1.0", message = "Amount must be greater than 0")
    @DecimalMax(value = "1000000.0", message = "Amount is too large")
    private Double amount;

    @NotBlank(message = "Payment mode is required")
    @Pattern(regexp = "^(Cash|Debit Card|Credit Card|UPI|Net Banking)$",
            message = "Payment mode must be Cash, Debit Card, Credit Card, UPI or Net Banking")
    private String paymentMode;

    @NotNull(message = "Expense date is required")
    @PastOrPresent(message = "Expense date cannot be in future")
    private LocalDate expenseDate;

    public ExpenseRecord() {
    }

    public Long getExpenseId() {
        return expenseId;
    }

    public void setExpenseId(Long expenseId) {
        this.expenseId = expenseId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public LocalDate getExpenseDate() {
        return expenseDate;
    }

    public void setExpenseDate(LocalDate expenseDate) {
        this.expenseDate = expenseDate;
    }
}