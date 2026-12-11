package com.example.bankingsystem.service;

import com.example.bankingsystem.dto.AccountRequest;
import com.example.bankingsystem.dto.AccountResponse;
import com.example.bankingsystem.model.Account;
import com.example.bankingsystem.repository.AccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public AccountResponse saveAccount(AccountRequest accountRequest) {
        Account account = new Account();
        account.setAccountName(accountRequest.accountName());
        account.setBalance(accountRequest.balance());
        return AccountResponse.toAccountEntity(accountRepository.save(account));
    }

    public List<AccountResponse> getAll() {
        return accountRepository.findAll()
                .stream()
                .map(AccountResponse::toAccountEntity)
                .toList();
    }

    public AccountResponse getAccountById(Integer id) {

        return AccountResponse.toAccountEntity(findAccountOrThrow(id));
    }
    public AccountResponse updateAccount (Integer id , AccountRequest account) {
        Account existedAccount = findAccountOrThrow(id);
        existedAccount.setAccountName(account.accountName());
        existedAccount.setBalance(account.balance());
        return AccountResponse.toAccountEntity(accountRepository.save(existedAccount));
    }

    public String deleteAccount(Integer id) {
        Account existedAccount = accountRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        accountRepository.delete(existedAccount);
        return "Delete Success!";

        }


    private Account findAccountOrThrow(Integer id){
        return accountRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}


