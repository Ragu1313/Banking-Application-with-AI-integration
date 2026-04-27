// FinancialProfileController.java
package com.example.bankapp.controller;

import com.example.bankapp.entity.FinancialProfile;
import com.example.bankapp.service.FinancialProfileService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/profile")
public class FinancialProfileController {

    private final FinancialProfileService financialProfileService;

    public FinancialProfileController(FinancialProfileService financialProfileService) {
        this.financialProfileService = financialProfileService;
    }

    @PostMapping("/save")
    public ResponseEntity<FinancialProfile> saveProfile(
            @Valid @RequestBody FinancialProfile profile) {

        return financialProfileService.saveProfile(profile);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<FinancialProfile> updateProfile(
            @PathVariable Long id,
            @Valid @RequestBody FinancialProfile profile) {

        return financialProfileService.updateProfile(id, profile);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<FinancialProfile> getProfileByCustomerId(
            @PathVariable Long customerId) {

        return financialProfileService.getProfileByCustomerId(customerId);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteProfile(
            @PathVariable Long id) {

        return financialProfileService.deleteProfile(id);
    }

    @GetMapping("/analyze/{customerId}")
    public ResponseEntity<String> analyzeLoanCapacity(
            @PathVariable Long customerId) {

        return financialProfileService.analyzeLoanCapacity(customerId);
    }
}