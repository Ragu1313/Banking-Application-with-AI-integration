// CustomerService.java
package com.example.bankapp.service;

import com.example.bankapp.entity.Customer;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface CustomerService {

    ResponseEntity<Customer> registerCustomer(Customer customer);

    ResponseEntity<Customer> updateCustomer(Long customerId, Customer customer);

    ResponseEntity<Customer> getCustomerById(Long customerId);

    ResponseEntity<List<Customer>> getAllCustomers();

    ResponseEntity<String> deleteCustomer(Long customerId);

}