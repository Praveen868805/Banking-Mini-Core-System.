package com.example.demo.dto.response;

import lombok.*;

import java.math.BigDecimal;

import com.example.demo.enums.AccountType;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountResponse {

    private Long accountId;

    private String accountNumber;

    private AccountType accountType;

    private BigDecimal balance;

    private Long customerId;
}