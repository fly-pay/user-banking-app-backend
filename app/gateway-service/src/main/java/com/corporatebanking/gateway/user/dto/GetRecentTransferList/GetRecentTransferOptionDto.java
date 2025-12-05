package com.corporatebanking.gateway.user.dto.GetRecentTransferList;


import com.corporatebanking.gateway.user.dto.GetTransactionHistory.GetAccountResDto;
import com.corporatebanking.gateway.user.dto.GetTransactionHistory.GetUserResDto;

public record GetRecentTransferOptionDto(
        GetUserResDto getUserResDto,
        GetAccountResDto getAccountResDto,
        boolean isIncome
) {}
