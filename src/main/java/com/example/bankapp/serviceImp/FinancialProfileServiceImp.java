// FinancialProfileServiceImp.java
package com.example.bankapp.serviceImp;

import com.example.bankapp.entity.FinancialProfile;
import com.example.bankapp.repo.FinancialProfileRepo;
import com.example.bankapp.service.FinancialProfileService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class FinancialProfileServiceImp implements FinancialProfileService {

    private final FinancialProfileRepo financialProfileRepo;

    public FinancialProfileServiceImp(FinancialProfileRepo financialProfileRepo) {
        this.financialProfileRepo = financialProfileRepo;
    }

    @Override
    public ResponseEntity<FinancialProfile> saveProfile(FinancialProfile profile) {

        FinancialProfile savedProfile = financialProfileRepo.save(profile);
        return new ResponseEntity<>(savedProfile, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<FinancialProfile> updateProfile(Long profileId, FinancialProfile profile) {

        if (financialProfileRepo.existsById(profileId)) {
            profile.setProfileId(profileId);
            FinancialProfile updatedProfile = financialProfileRepo.save(profile);
            return new ResponseEntity<>(updatedProfile, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<FinancialProfile> getProfileByCustomerId(Long customerId) {

        FinancialProfile profile = financialProfileRepo.findAll()
                .stream()
                .filter(p -> p.getCustomer().getCustomerId().equals(customerId))
                .findFirst()
                .orElse(null);

        if (profile != null) {
            return new ResponseEntity<>(profile, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<String> deleteProfile(Long profileId) {

        if (financialProfileRepo.existsById(profileId)) {
            financialProfileRepo.deleteById(profileId);
            return new ResponseEntity<>("Profile Deleted Successfully", HttpStatus.OK);
        }

        return new ResponseEntity<>("Profile Not Found", HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<String> analyzeLoanCapacity(Long customerId) {

        FinancialProfile profile = financialProfileRepo.findAll()
                .stream()
                .filter(p -> p.getCustomer().getCustomerId().equals(customerId))
                .findFirst()
                .orElse(null);

        if (profile == null) {
            return new ResponseEntity<>("Profile Not Found", HttpStatus.NOT_FOUND);
        }

        double availableAmount =
                profile.getMonthlyIncome()
                        - profile.getMonthlyExpense()
                        - profile.getCurrentEmiAmount();

        double loanCapacity = availableAmount * 20;

        String result = "Eligible Loan Amount: " + loanCapacity;

        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}