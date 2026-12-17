package com.example.bankingsystem.controller;

import com.example.bankingsystem.dto.CustomerRequest;
import com.example.bankingsystem.dto.CustomerResponse;
import com.example.bankingsystem.model.Customer;
import com.example.bankingsystem.service.CustomerService;
import jakarta.validation.Valid;
import jdk.jfr.Registered;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse saveCustomer(@Valid @RequestBody CustomerRequest request) {

        return customerService.saveCustom(request);
    }

    @GetMapping
    public List<CustomerResponse>getAll(){
        return customerService.getAll();
    }
    @GetMapping("/{id}")
    public CustomerResponse findById(@PathVariable Integer id){
        return customerService.getCustomerById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable Integer id){
        customerService.deleteCustomer(id);
    }
    @PutMapping("/{id}")
    public CustomerResponse updateCustomer(@PathVariable Integer id, @RequestBody CustomerRequest customerRequest){
        return customerService.updateCustomer(id,customerRequest);
    }


    
}
