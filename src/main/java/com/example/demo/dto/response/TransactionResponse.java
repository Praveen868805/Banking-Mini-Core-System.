package com.example.demo.dto.response;


import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.demo.enums.TransactionStatus;
import com.example.demo.enums.TransactionType;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionResponse {

    private Long transactionId;

    private String referenceNumber;

    private TransactionType transactionType;

    private TransactionStatus status;

    private BigDecimal amount;

    private LocalDateTime transactionTime;
}