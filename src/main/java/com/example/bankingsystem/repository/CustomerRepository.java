package com.example.bankingsystem.repository;

import com.example.bankingsystem.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    boolean existsByGmail(String gmail);

    boolean existsByGmailAndIdNot(String gmail, Integer id);

}