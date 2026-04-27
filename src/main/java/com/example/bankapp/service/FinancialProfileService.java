// FinancialProfileService.java
package com.example.bankapp.service;

import com.example.bankapp.entity.FinancialProfile;
import org.springframework.http.ResponseEntity;

public interface FinancialProfileService {

    ResponseEntity<FinancialProfile> saveProfile(FinancialProfile profile);

    ResponseEntity<FinancialProfile> updateProfile(Long profileId, FinancialProfile profile);

    ResponseEntity<FinancialProfile> getProfileByCustomerId(Long customerId);

    ResponseEntity<String> deleteProfile(Long profileId);

    ResponseEntity<String> analyzeLoanCapacity(Long customerId);
}