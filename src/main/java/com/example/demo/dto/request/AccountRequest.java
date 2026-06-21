package com.example.demo.dto.request;


import com.example.demo.enums.AccountType;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountRequest {

    @NotNull(message = "Customer Id is required")
    private Long customerId;

    @NotNull(message = "Account type is required")
    private AccountType accountType;

    private Double initialDeposit;
}