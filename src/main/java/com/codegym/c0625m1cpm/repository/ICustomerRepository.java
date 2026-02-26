package com.codegym.c0625m1cpm.repository;

import com.codegym.c0625m1cpm.model.Customer;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ICustomerRepository extends CrudRepository<Customer, Long> {
    //method 1
    List<Customer> findByLastName(String lastName);
    //method 2
    @Query("select c from Customer c where c.lastName = ?1")
    List<Customer> findByLastNameWithQuerykajkajsdfksjdfhkjsdfhkjsdfkhsdkfjhksdjfhksdfkjs(String lastName);
    //method 3

}
