package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Account;

public interface AccountService {

    Account createAccount(Long customerId, Account account);

    Account getAccount(Long id);

    List<Account> getAllAccounts();
}