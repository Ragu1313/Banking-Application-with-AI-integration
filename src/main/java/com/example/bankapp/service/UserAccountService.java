// UserAccountService.java
package com.example.bankapp.service;

import com.example.bankapp.entity.AccountStatus;
import com.example.bankapp.entity.UserAccount;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface UserAccountService {

    ResponseEntity<UserAccount> createAccount(UserAccount userAccount);

    ResponseEntity<UserAccount> login(String username, String password);

    ResponseEntity<UserAccount> getAccountById(Long userId);

    ResponseEntity<List<UserAccount>> getAllAccounts();

    ResponseEntity<UserAccount> updateStatus(Long userId, AccountStatus status);

    ResponseEntity<String> deleteAccount(Long userId);

    boolean existsByUsername(String username);
}