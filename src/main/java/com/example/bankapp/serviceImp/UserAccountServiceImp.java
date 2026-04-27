// UserAccountServiceImp.java
package com.example.bankapp.serviceImp;

import com.example.bankapp.entity.AccountStatus;
import com.example.bankapp.entity.UserAccount;
import com.example.bankapp.repo.UserAccountRepo;
import com.example.bankapp.service.UserAccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserAccountServiceImp implements UserAccountService {

    private final UserAccountRepo userAccountRepo;

    public UserAccountServiceImp(UserAccountRepo userAccountRepo) {
        this.userAccountRepo = userAccountRepo;
    }

    @Override
    public ResponseEntity<UserAccount> createAccount(UserAccount userAccount) {

        UserAccount savedAccount = userAccountRepo.save(userAccount);
        return new ResponseEntity<>(savedAccount, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<UserAccount> login(String username, String password) {

        UserAccount account = userAccountRepo.findAll()
                .stream()
                .filter(a -> a.getUsername().equals(username)
                        && a.getPassword().equals(password))
                .findFirst()
                .orElse(null);

        if (account != null) {
            return new ResponseEntity<>(account, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    @Override
    public ResponseEntity<UserAccount> getAccountById(Long userId) {

        return userAccountRepo.findById(userId)
                .map(account -> new ResponseEntity<>(account, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Override
    public ResponseEntity<List<UserAccount>> getAllAccounts() {

        List<UserAccount> accounts = userAccountRepo.findAll();
        return new ResponseEntity<>(accounts, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<UserAccount> updateStatus(Long userId, AccountStatus status) {

        UserAccount account = userAccountRepo.findById(userId).orElse(null);

        if (account != null) {
            account.setStatus(status);
            UserAccount updatedAccount = userAccountRepo.save(account);
            return new ResponseEntity<>(updatedAccount, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<String> deleteAccount(Long userId) {

        if (userAccountRepo.existsById(userId)) {
            userAccountRepo.deleteById(userId);
            return new ResponseEntity<>("Account Deleted Successfully", HttpStatus.OK);
        }

        return new ResponseEntity<>("Account Not Found", HttpStatus.NOT_FOUND);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userAccountRepo.existsByUsername(username);
    }
}