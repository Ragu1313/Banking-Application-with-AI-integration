// TransactionRecordRepo.java
package com.example.bankapp.repo;

import com.example.bankapp.entity.TransactionRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRecordRepo
        extends JpaRepository<TransactionRecord, Long> {

}