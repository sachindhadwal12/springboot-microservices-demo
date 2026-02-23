package com.learning.customer_service.service;

import com.learning.customer_service.exception.CustomerAlreadyExistException;
import com.learning.customer_service.exception.CustomerNotFoundException;
import com.learning.customer_service.model.Customer;

import java.util.List;

public interface CustomerDao {
public Customer addCustomer(Customer customer) throws CustomerAlreadyExistException;
public List<Customer> getAllCustomers();
public Customer getCustomerById(Long id) throws CustomerNotFoundException;
public Customer updateCustomer(Customer customer) throws CustomerNotFoundException;
public void deleteCustomer(Long id) throws CustomerNotFoundException;

}
