package com.codegym.c0625m1cpm.service;

import com.codegym.c0625m1cpm.model.Customer;

import java.util.List;

public interface ICustomerService extends IGeneralService<Customer>{

    List<Customer> findByLastName(String lastName);

    List<Customer> findByLastNameWithQuery(String lastName) throws Exception;

    Iterable<Customer> findAllWithException() throws Exception;
}
