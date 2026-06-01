package com.demo.customer.account.service;

import com.demo.customer.account.entity.Customer;
import com.demo.customer.account.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository repository;

    @InjectMocks
    private CustomerServiceImpl service;

    @Test
    void shouldCreateCustomer() {

        Customer customer = new Customer();

        customer.setFirstName("Steve");

        when(repository.save(any(Customer.class)))
                .thenReturn(customer);

        Customer saved =
                service.createCustomer(customer);

        assertEquals("Steve",
                saved.getFirstName());

        verify(repository, times(1))
                .save(customer);
    }
}