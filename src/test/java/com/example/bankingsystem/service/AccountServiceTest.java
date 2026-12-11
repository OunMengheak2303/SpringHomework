package com.example.bankingsystem.service;

import com.example.bankingsystem.dto.AccountRequest;
import com.example.bankingsystem.dto.AccountResponse;
import com.example.bankingsystem.repository.AccountRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
class AccountServiceTest {

    @Autowired
    private AccountRepository accountRepository;

    @Test
    void savesAccountFromRequest() {
        AccountService accountService = new AccountService(accountRepository);

        AccountResponse savedAccount = accountService.saveAccount(
                new AccountRequest("Everyday", new BigDecimal("42.50"))
        );

        assertNotNull(savedAccount.id());
        assertEquals("Everyday", savedAccount.accountName());
        assertEquals(0, savedAccount.balance().compareTo(new BigDecimal("42.50")));
    }
}