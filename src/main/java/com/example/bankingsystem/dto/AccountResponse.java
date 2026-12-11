package com.example.bankingsystem.dto;

import com.example.bankingsystem.model.Account;
import lombok.Builder;

import java.math.BigDecimal;
@Builder
public record AccountResponse (Integer id, String accountName, BigDecimal balance){
    public static AccountResponse toAccountEntity(Account account){
        return new AccountResponse(
                account.getId(),
                account.getAccountName(),
                account.getBalance()
        );
    }
}
