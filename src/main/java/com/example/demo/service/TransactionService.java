package com.example.demo.service;

import com.example.demo.dto.request.DepositRequest;
import com.example.demo.dto.request.TransferRequest;
import com.example.demo.dto.request.WithdrawRequest;

public interface TransactionService {

    void deposit(DepositRequest request);

    void withdraw(WithdrawRequest request);

    void transfer(TransferRequest request);
}