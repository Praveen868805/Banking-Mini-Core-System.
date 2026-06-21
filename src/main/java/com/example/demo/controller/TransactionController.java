package com.example.demo.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.request.DepositRequest;
import com.example.demo.dto.request.TransferRequest;
import com.example.demo.dto.request.WithdrawRequest;
import com.example.demo.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/deposit")
    public ResponseEntity<String> deposit(
            @RequestBody DepositRequest request) {

        transactionService.deposit(request);

        return ResponseEntity.ok(
                "Amount deposited successfully");
    }

    @PostMapping("/withdraw")
    public ResponseEntity<String> withdraw(
            @RequestBody WithdrawRequest request) {

        transactionService.withdraw(request);

        return ResponseEntity.ok(
                "Amount withdrawn successfully");
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(
            @RequestBody TransferRequest request) {

        transactionService.transfer(request);

        return ResponseEntity.ok(
                "Fund transferred successfully");
    }
}