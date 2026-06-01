package com.demo.customer.account.service;

import com.demo.customer.account.entity.Customer;
import com.demo.customer.account.exception.CustomerNotFoundException;
import com.demo.customer.account.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;

    public CustomerServiceImpl(CustomerRepository repository) {
        this.repository = repository;
    }

    @Override
    public Customer createCustomer(Customer customer) {
        return repository.save(customer);
    }

    @Override
    public Customer getCustomer(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found: " + id));
    }

    @Override
    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    @Override
    public Customer updateCustomer(Long id,
                                   Customer customer) {

        Customer existing = getCustomer(id);

        existing.setFirstName(customer.getFirstName());
        existing.setLastName(customer.getLastName());
        existing.setEmail(customer.getEmail());
        existing.setPhoneNumber(customer.getPhoneNumber());
        existing.setAccountBalance(customer.getAccountBalance());

        return repository.save(existing);
    }

    @Override
    public void deleteCustomer(Long id) {

        Customer existing = getCustomer(id);

        repository.delete(existing);
    }
}