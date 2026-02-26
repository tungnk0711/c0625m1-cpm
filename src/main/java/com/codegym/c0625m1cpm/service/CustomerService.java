package com.codegym.c0625m1cpm.service;

import com.codegym.c0625m1cpm.model.Customer;
import com.codegym.c0625m1cpm.repository.ICustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService implements ICustomerService{

    @Autowired
    private ICustomerRepository customerRepository;
    @Override
    public Iterable<Customer> findAll() {
        return customerRepository.findAll();
    }

    @Override
    public void save(Customer customer) {
        customerRepository.save(customer);
    }

    @Override
    public Optional<Customer> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public void remove(Long id) {

    }

    @Override
    public List<Customer> findByLastName(String lastName) {
        return customerRepository.findByLastName(lastName);
    }

    @Override
    public List<Customer> findByLastNameWithQuery(String lastName) {
        return customerRepository.findByLastNameWithQuerykajkajsdfksjdfhkjsdfhkjsdfkhsdkfjhksdjfhksdfkjs(lastName);
    }
}
