package com.corporatebanking.gateway.user.dto.GetRecentTransferList;

import java.util.List;

public record GetRecentTransferDataDto(
        List<GetRecentTransferOptionDto> getTransactionHistoryOptionDtoList
) {}