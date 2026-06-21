package com.example.demo.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Account;
import com.example.demo.service.AccountService;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping("/{customerId}")
    public Account createAccount(
            @PathVariable Long customerId,
            @RequestBody Account account) {

        return accountService.createAccount(
                customerId,
                account);
    }

    @GetMapping("/{id}")
    public Account getAccount(
            @PathVariable Long id) {

        return accountService.getAccount(id);
    }

    @GetMapping
    public List<Account> getAllAccounts() {

        return accountService.getAllAccounts();
    }
}