package com.learning.customer_service.service;

import com.learning.customer_service.exception.CustomerAlreadyExistException;
import com.learning.customer_service.exception.CustomerNotFoundException;
import com.learning.customer_service.model.Customer;
import com.learning.customer_service.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService implements CustomerDao {

    @Autowired
    private CustomerRepository repository;

    @Override
    public Customer addCustomer(Customer customer) throws CustomerAlreadyExistException {
        Optional<Customer> optionalCustomer = repository.findById(customer.getId());
        if(optionalCustomer.isEmpty()){
         return    repository.save(customer);
        }
        else {
            throw  new CustomerAlreadyExistException("Customer already exist");
        }
    }

    @Override
    public List<Customer> getAllCustomers() {
        return repository.findAll();

    }

    @Override
    public Customer getCustomerById(Long id) throws CustomerNotFoundException {
        Optional<Customer> optionalCustomer = repository.findById(id);
        if(optionalCustomer.isEmpty()){
            throw  new CustomerNotFoundException("Customer not found");
        }
        else {
            return optionalCustomer.get();
        }
    }



    @Override
    public Customer updateCustomer(Customer customer) throws CustomerNotFoundException {

        Optional<Customer> optionalCustomer = repository.findById(customer.getId());
        if(optionalCustomer.isEmpty()){
            throw  new CustomerNotFoundException("Customer not found");
        }
        else {
        return     repository.save(customer);
        }
    }

    @Override
    public void deleteCustomer(Long id) throws CustomerNotFoundException {
      Optional<Customer> optionalCustomer = repository.findById(id);
      if(optionalCustomer.isEmpty()){
          throw  new CustomerNotFoundException("Customer not found");
      }
      else {
          repository.delete(optionalCustomer.get());
      }
    }
}
