// ExpenseRecordRepo.java
package com.example.bankapp.repo;

import com.example.bankapp.entity.ExpenseRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRecordRepo extends JpaRepository<ExpenseRecord, Long> {

}