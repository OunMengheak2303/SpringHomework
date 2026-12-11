package com.example.bankingsystem.repository;


import com.example.bankingsystem.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface CustomerRepository extends JpaRepository<Customer,Integer>{
    Optional<Customer>findById(Integer id);

    List<Customer> id(Integer id);

}
