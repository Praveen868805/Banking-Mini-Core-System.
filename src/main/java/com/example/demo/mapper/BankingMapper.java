package com.example.demo.mapper;

import com.example.demo.dto.response.*;
import com.example.demo.entity.*;

public class BankingMapper {

    private BankingMapper() {
    }

    public static CustomerResponse toCustomerResponse(
            Customer customer) {

        return CustomerResponse.builder()
                .customerId(customer.getCustomerId())
                .fullName(customer.getFullName())
                .email(customer.getEmail())
                .mobile(customer.getMobile())
                .build();
    }

    public static AccountResponse toAccountResponse(
            Account account) {

        return AccountResponse.builder()
                .accountId(account.getAccountId())
                .accountNumber(account.getAccountNumber())
                .accountType(account.getAccountType())
                .balance(account.getBalance())
                .customerId(
                        account.getCustomer().getCustomerId())
                .build();
    }

    public static TransactionResponse toTransactionResponse(
            Transaction transaction) {

        return TransactionResponse.builder()
                .transactionId(
                        transaction.getTransactionId())
                .referenceNumber(
                        transaction.getReferenceNumber())
                .transactionType(
                        transaction.getTransactionType())
                .status(transaction.getStatus())
                .amount(transaction.getAmount())
                .transactionTime(
                        transaction.getTransactionTime())
                .build();
    }

    public static StatementResponse toStatementResponse(
            Transaction transaction) {

        return StatementResponse.builder()
                .referenceNumber(
                        transaction.getReferenceNumber())
                .transactionType(
                        transaction.getTransactionType().name())
                .amount(transaction.getAmount())
                .transactionTime(
                        transaction.getTransactionTime())
                .build();
    }
}