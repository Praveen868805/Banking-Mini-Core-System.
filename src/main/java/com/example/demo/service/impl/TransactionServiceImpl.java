package com.example.demo.service.impl;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.request.DepositRequest;
import com.example.demo.dto.request.TransferRequest;
import com.example.demo.dto.request.WithdrawRequest;
import com.example.demo.entity.Account;
import com.example.demo.entity.Transaction;
import com.example.demo.enums.TransactionType;
import com.example.demo.exception.InsufficientBalanceException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.AccountRepository;
import com.example.demo.repository.TransactionRepository;
import com.example.demo.service.TransactionService;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl
        implements TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    @Override
    @Transactional
    public void deposit(DepositRequest request) {

        Account account =
                accountRepository.findById(request.getAccountId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Account not found"));

        account.setBalance(
                account.getBalance().add(request.getAmount()));

        accountRepository.save(account);

        saveTransaction(
                account,
                request.getAmount(),
                TransactionType.DEPOSIT);
    }

    @Override
    @Transactional
    public void withdraw(WithdrawRequest request) {

        Account account =
                accountRepository.findById(request.getAccountId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Account not found"));

        if (account.getBalance()
                .compareTo(request.getAmount()) < 0) {

            throw new InsufficientBalanceException(
                    "Insufficient balance");
        }

        account.setBalance(
                account.getBalance()
                        .subtract(request.getAmount()));

        accountRepository.save(account);

        saveTransaction(
                account,
                request.getAmount(),
                TransactionType.WITHDRAWAL);
    }

    @Override
    @Transactional
    public void transfer(TransferRequest request) {

        Account sender =
                accountRepository.findById(
                        request.getFromAccountId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Sender account not found"));

        Account receiver =
                accountRepository.findById(
                        request.getToAccountId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Receiver account not found"));

        if (sender.getBalance()
                .compareTo(request.getAmount()) < 0) {

            throw new InsufficientBalanceException(
                    "Insufficient balance");
        }

        sender.setBalance(
                sender.getBalance()
                        .subtract(request.getAmount()));

        receiver.setBalance(
                receiver.getBalance()
                        .add(request.getAmount()));

        accountRepository.save(sender);
        accountRepository.save(receiver);

        saveTransaction(
                sender,
                request.getAmount(),
                TransactionType.TRANSFER_OUT);

        saveTransaction(
                receiver,
                request.getAmount(),
                TransactionType.TRANSFER_IN);
    }

    private void saveTransaction(
            Account account,
            java.math.BigDecimal amount,
            TransactionType type) {

        Transaction transaction =
                Transaction.builder()
                        .referenceNumber(
                                UUID.randomUUID().toString())
                        .transactionType(type)
                        .amount(amount)
                        .transactionTime(
                                LocalDateTime.now())
                        .account(account)
                        .build();

        transactionRepository.save(transaction);
    }
}