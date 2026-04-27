// CustomerController.java
package com.example.bankapp.controller;

import com.example.bankapp.entity.Customer;
import com.example.bankapp.service.CustomerService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/toRegister")
    public String showRegisterPage() {
        return "CustomerRegister";   // CustomerRegister.jsp
    }

//    @PostMapping("/register")
//    public ResponseEntity<Customer> registerCustomer(
//            @Valid @RequestBody Customer customer) {
//
//        return customerService.registerCustomer(customer);
//    }

    @PostMapping("/register")
    public String registerCustomer(
            @Valid Customer customer,
            BindingResult result,
            Model model) {

        if(result.hasErrors()) {
            return "register";
        }
        customer.setBalance(customer.getSalary());
        customerService.registerCustomer(customer);

        model.addAttribute("customer", customer);
        return "AccountCreate";
    }

    @PutMapping("/update/{id}")
    public Customer  updateCustomer(
            @PathVariable Long id,
            @Valid @RequestBody Customer customer) {

        ResponseEntity<Customer> updatecustomer = customerService.updateCustomer(id, customer);

        return updatecustomer.getBody();
    }

    @GetMapping("/{id}")
    public Customer  getCustomerById(
            @PathVariable Long id) {

        ResponseEntity<Customer> customerResult =  customerService.getCustomerById(id);
        return customerResult.getBody();
    }

    @GetMapping("/all")
    public List<Customer>  getAllCustomers() {

        ResponseEntity<List<Customer>> listCustomer =  customerService.getAllCustomers();
        return listCustomer.getBody();
    }

    @DeleteMapping("/delete/{id}")
    public String  deleteCustomer(
            @PathVariable Long id) {

        ResponseEntity<String> response =  customerService.deleteCustomer(id);
        return response.getBody();
    }

    @GetMapping("/getBalance")
    public String getBalance(
            HttpSession session,
            Model model) {

        Customer customer =
                (Customer) session.getAttribute("customer");

        model.addAttribute("balance", customer.getBalance());
        model.addAttribute("customer", customer);

        return "balance";
    }

    @GetMapping("/edit-profile")
    public String editProfile(Model model,HttpSession session){
        model.addAttribute("customer",session.getAttribute("customer"));
        return "editProfile";
    }

    @PostMapping("/save-update-profile")
    public String saveUpdatedProfile(
            @Valid @ModelAttribute("customer") Customer customer,
            BindingResult result,
            HttpSession session) {

        if (result.hasErrors()) {
            return "editProfile";
        }

        Customer sessionCustomer = (Customer) session.getAttribute("customer");

        customer.setCustomerId(sessionCustomer.getCustomerId());
        customer.setBalance(sessionCustomer.getBalance());

        Customer updatedCustomer = customerService.updateCustomer(sessionCustomer.getCustomerId(), customer).getBody();

        session.setAttribute("customer", updatedCustomer);

        return "home";
    }

}