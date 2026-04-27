package com.example.bankapp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "financial_profile")
public class FinancialProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long profileId;

    @NotNull(message = "Customer is required")
    @OneToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @NotNull(message = "Monthly income is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Monthly income must be greater than 0")
    @DecimalMax(value = "10000000.0", message = "Monthly income is too large")
    private Double monthlyIncome;

    @NotNull(message = "Monthly expense is required")
    @DecimalMin(value = "0.0", message = "Monthly expense cannot be negative")
    @DecimalMax(value = "10000000.0", message = "Monthly expense is too large")
    private Double monthlyExpense;

    @NotNull(message = "Current EMI amount is required")
    @DecimalMin(value = "0.0", message = "Current EMI cannot be negative")
    @DecimalMax(value = "10000000.0", message = "Current EMI is too large")
    private Double currentEmiAmount;

    @NotNull(message = "Monthly savings is required")
    @DecimalMin(value = "0.0", message = "Monthly savings cannot be negative")
    @DecimalMax(value = "10000000.0", message = "Monthly savings is too large")
    private Double monthlySavings;

    @NotNull(message = "Credit score is required")
    @Min(value = 300, message = "Credit score must be at least 300")
    @Max(value = 900, message = "Credit score must be at most 900")
    private Integer creditScore;

    @NotNull(message = "Dependents count is required")
    @Min(value = 0, message = "Dependents count cannot be negative")
    @Max(value = 20, message = "Dependents count is too high")
    private Integer dependentsCount;

    private LocalDateTime updatedDate = LocalDateTime.now();

    public FinancialProfile() {
    }

    public Long getProfileId() {
        return profileId;
    }

    public void setProfileId(Long profileId) {
        this.profileId = profileId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Double getMonthlyIncome() {
        return monthlyIncome;
    }

    public void setMonthlyIncome(Double monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }

    public Double getMonthlyExpense() {
        return monthlyExpense;
    }

    public void setMonthlyExpense(Double monthlyExpense) {
        this.monthlyExpense = monthlyExpense;
    }

    public Double getCurrentEmiAmount() {
        return currentEmiAmount;
    }

    public void setCurrentEmiAmount(Double currentEmiAmount) {
        this.currentEmiAmount = currentEmiAmount;
    }

    public Double getMonthlySavings() {
        return monthlySavings;
    }

    public void setMonthlySavings(Double monthlySavings) {
        this.monthlySavings = monthlySavings;
    }

    public Integer getCreditScore() {
        return creditScore;
    }

    public void setCreditScore(Integer creditScore) {
        this.creditScore = creditScore;
    }

    public Integer getDependentsCount() {
        return dependentsCount;
    }

    public void setDependentsCount(Integer dependentsCount) {
        this.dependentsCount = dependentsCount;
    }

    public LocalDateTime getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDateTime updatedDate) {
        this.updatedDate = updatedDate;
    }
}