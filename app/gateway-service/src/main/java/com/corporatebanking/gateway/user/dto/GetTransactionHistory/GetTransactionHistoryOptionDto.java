package com.corporatebanking.gateway.user.dto.GetTransactionHistory;

public record GetTransactionHistoryOptionDto(
        GetUserResDto getUserResDto,
        GetAccountResDto getAccountResDto,
        boolean isIncome
) {
}
