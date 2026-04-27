// UserAccountRepo.java
package com.example.bankapp.repo;

import com.example.bankapp.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserAccountRepo extends JpaRepository<UserAccount, Long> {

    boolean existsByUsername(String username);
}