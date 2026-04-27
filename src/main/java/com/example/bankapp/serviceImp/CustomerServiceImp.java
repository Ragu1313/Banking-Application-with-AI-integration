// CustomerServiceImp.java
package com.example.bankapp.serviceImp;

import com.example.bankapp.entity.Customer;
import com.example.bankapp.repo.CustomerRepo;
import com.example.bankapp.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImp implements CustomerService {

    private final CustomerRepo customerRepo;

    public CustomerServiceImp(CustomerRepo customerRepo) {
        this.customerRepo = customerRepo;
    }

    @Override
    public ResponseEntity<Customer> registerCustomer(Customer customer) {
        Customer savedCustomer = customerRepo.save(customer);
        return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<Customer> updateCustomer(Long customerId, Customer customer) {

        if (customerRepo.existsById(customerId)) {
            customer.setCustomerId(customerId);
            Customer updatedCustomer = customerRepo.save(customer);
            return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<Customer> getCustomerById(Long customerId) {

        return customerRepo.findById(customerId)
                .map(customer -> new ResponseEntity<>(customer, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Override
    public ResponseEntity<List<Customer>> getAllCustomers() {

        List<Customer> customers = customerRepo.findAll();
        return new ResponseEntity<>(customers, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<String> deleteCustomer(Long customerId) {

        if (customerRepo.existsById(customerId)) {
            customerRepo.deleteById(customerId);
            return new ResponseEntity<>("Customer Deleted Successfully", HttpStatus.OK);
        }

        return new ResponseEntity<>("Customer Not Found", HttpStatus.NOT_FOUND);
    }
}