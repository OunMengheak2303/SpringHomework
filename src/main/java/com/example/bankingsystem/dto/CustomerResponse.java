package com.example.bankingsystem.dto;


import com.example.bankingsystem.model.Customer;
import lombok.Builder;

@Builder
public record CustomerResponse(Integer id ,String customerName,String gmail,String phone) {
    public static CustomerResponse toCustomerEntity(Customer customer){
        return new CustomerResponse(
                customer.getId(),
                customer.getCustomerName(),
                customer.getPhone(),
                customer.getGmail()
        );
    }

}
