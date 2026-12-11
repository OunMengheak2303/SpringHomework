package com.example.bankingsystem.controller;

import com.example.bankingsystem.dto.AccountRequest;
import com.example.bankingsystem.dto.AccountResponse;
import com.example.bankingsystem.service.AccountService;
import com.example.bankingsystem.model.Account;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public AccountResponse createAccount(@RequestBody AccountRequest accountRequest) {return accountService.saveAccount(accountRequest);
    }
    @GetMapping
    public List<AccountResponse> getAll(){
        return accountService.getAll();
    }
    @GetMapping("/{id}")
    public AccountResponse findById(@PathVariable Integer id){
        return accountService.getAccountById(id);
    }
    @DeleteMapping("/{id}")
    public String deleteAccount(@PathVariable Integer id){
        return accountService.deleteAccount(id);
    }
    @PutMapping("/{id}")
    public AccountResponse updateAccount(@PathVariable Integer id,@RequestBody AccountRequest accountRequest){
        return accountService.updateAccount(id,accountRequest);
    }


}