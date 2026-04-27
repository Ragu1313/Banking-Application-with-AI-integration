// UserAccountController.java
package com.example.bankapp.controller;

import com.example.bankapp.dto.Login;
import com.example.bankapp.entity.AccountStatus;
import com.example.bankapp.entity.Customer;
import com.example.bankapp.entity.UserAccount;
import com.example.bankapp.service.CustomerService;
import com.example.bankapp.service.UserAccountService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/account")
public class UserAccountController {


    private final UserAccountService userAccountService;

    @Autowired
    private CustomerService customerService;

    public UserAccountController(UserAccountService userAccountService) {
        this.userAccountService = userAccountService;
    }

    @PostMapping("/create")
    public String  createAccount(
            @Valid @ModelAttribute UserAccount userAccount, Model model) {
        userAccountService.createAccount(userAccount);
        return "login";
    }

    @GetMapping("/tologin")
    public String toLogin(){
        return "login";
    }


    @PostMapping("/validate")
    public String login(
            @ModelAttribute Login login,
            HttpSession session) {
        System.out.println(login.getUserName());
        ResponseEntity<UserAccount> response =
                userAccountService.login(
                        login.getUserName(),
                        login.getPassword());

        if (response.getBody() == null) {
            return "login";
        }

        UserAccount user = response.getBody();

        Customer customer = user.getCustomer();

        session.setAttribute("user", user);
        session.setAttribute("customer", customer);

        return "home";
    }

    @GetMapping("/home")
    public String getHome(){
        return "home";
    }


    @GetMapping("/{id}")
    public UserAccount  getAccountById(
            @PathVariable Long id) {

        ResponseEntity<UserAccount> response = userAccountService.getAccountById(id);
        return response.getBody();
    }

    @GetMapping("/all")
    public List<UserAccount>  getAllAccounts() {

        ResponseEntity<List<UserAccount>> response =  userAccountService.getAllAccounts();
        return response.getBody();
    }

    @PutMapping("/status/{id}")
    public UserAccount  updateStatus(
            @PathVariable Long id,
            @RequestParam AccountStatus status) {

        ResponseEntity<UserAccount> response = userAccountService.updateStatus(id, status);
        return response.getBody();
    }

    @DeleteMapping("/delete/{id}")
    public String  deleteAccount(
            @PathVariable Long id) {

        ResponseEntity<String> response = userAccountService.deleteAccount(id);
        return response.getBody();
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "login";
    }

    @GetMapping("/check-username")
    @ResponseBody
    public String checkUsername(
            @RequestParam String username) {

        boolean exists =
                userAccountService.existsByUsername(username);

        if (exists) {
            return "EXISTS";
        }

        return "AVAILABLE";
    }
}