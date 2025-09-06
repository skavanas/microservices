package com.practice.Customer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private CustomerRepository customerRepository;
    @Autowired
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    public void registerCustomer(CustomerRegistrationRequest request) {
        Customer C =Customer.builder()
                .firstName(request.firstName)
                .lastName(request.lastName)
                .email(request.email)
                .build();
        customerRepository.save(C);
    }
}
