package com.example.bankingsystem.dto;
import java.math.BigDecimal;

public record AccountRequest (
        String accountName,
        BigDecimal balance
){


}
