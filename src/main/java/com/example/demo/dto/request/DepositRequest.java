package com.example.demo.dto.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DepositRequest {

    private Long accountId;

    private BigDecimal amount;
}