package com.corporatebanking.account.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AccountDto(
        String accountId,
        String accountNumber,
        String accountType,
        BigDecimal balance,
        String currency,
        String customerId,
        String customerName,
        String status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}