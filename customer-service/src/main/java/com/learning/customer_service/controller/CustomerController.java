package com.learning.customer_service.controller;

import com.learning.customer_service.exception.CustomerNotFoundException;
import com.learning.customer_service.model.Customer;
import com.learning.customer_service.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class CustomerController {

    @Autowired
    private CustomerService service;

    @PostMapping("customer")
    public ResponseEntity<?> createCustomer(@RequestBody Customer customer)  {
        Customer customer1 = service.addCustomer(customer);
        return new ResponseEntity<>(customer1, HttpStatus.CREATED);

    }
    @GetMapping("customer")
    public ResponseEntity<?> getAllCustomer(){
        return new ResponseEntity<>(service.getAllCustomers(),HttpStatus.OK);
    }
    @GetMapping("customer/{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable Long id){
        return new ResponseEntity<>(service.getCustomerById(id),HttpStatus.OK);
    }

    @DeleteMapping("customer/{id}")
    public ResponseEntity<?> deleteCustomerById(@PathVariable Long id){
        service.deleteCustomer(id);
        return new ResponseEntity<>("Deleted Customer with Id "+id,HttpStatus.OK);
    }

    @PutMapping("customer")
    public ResponseEntity<?> updateCustomer(@RequestBody Customer customer){
        return new ResponseEntity<>(service.updateCustomer(customer),HttpStatus.OK);
    }
}
