package com.example.demo.dto.response;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StatementResponse {

    private String referenceNumber;
    private String transactionType;
    private BigDecimal amount;
    private LocalDateTime transactionTime;
}