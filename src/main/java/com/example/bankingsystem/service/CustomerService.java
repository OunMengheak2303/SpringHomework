package com.example.bankingsystem.service;

import com.example.bankingsystem.dto.AccountRequest;
import com.example.bankingsystem.dto.AccountResponse;
import com.example.bankingsystem.dto.CustomerRequest;
import com.example.bankingsystem.dto.CustomerResponse;
import com.example.bankingsystem.model.Account;
import com.example.bankingsystem.model.Customer;
import com.example.bankingsystem.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    public CustomerResponse saveCustom(CustomerRequest customerRequest){
        Customer customer = new Customer();
        customer.setCustomerName(customerRequest.customerName());
        customer.setGmail(customerRequest.gmail());
        customer.setPhone(customerRequest.phone());
        return CustomerResponse.toCustomerEntity(customerRepository.save(customer));

    }
    public List<CustomerResponse> getAll(){
        return customerRepository.findAll()
                .stream()
                .map(CustomerResponse::toCustomerEntity)
                .toList();
    }
    public CustomerResponse getCustomerById(Integer id){
        return CustomerResponse.toCustomerEntity(findCustomerOrThrow(id));
    }

    private Customer findCustomerOrThrow(Integer id){
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    public CustomerResponse updateCustomer (Integer id , CustomerRequest customer) {
        Customer existedCustomer = findCustomerOrThrow(id);
        existedCustomer.setCustomerName(customer.customerName());
        existedCustomer.setGmail(customer.gmail());
        return CustomerResponse.toCustomerEntity(customerRepository.save(existedCustomer));
    }
    public void deleteCustomer(Integer id) {
        Customer existedCusomter = findCustomerOrThrow(id);
        customerRepository.delete(existedCusomter);
    }


}
