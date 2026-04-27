// FinancialProfileRepo.java
package com.example.bankapp.repo;

import com.example.bankapp.entity.FinancialProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FinancialProfileRepo extends JpaRepository<FinancialProfile, Long> {

}