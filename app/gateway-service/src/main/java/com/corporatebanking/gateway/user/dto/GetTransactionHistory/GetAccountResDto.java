package com.corporatebanking.gateway.user.dto.GetTransactionHistory;

public record GetAccountResDto(
    int id,
    String accountNumber,
    double balance
) {
}
