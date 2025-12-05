package com.corporatebanking.gateway.user.dto.GetTransactionHistory;

import java.util.List;

public record GetTransactionHistoryDataDto(
        List<GetTransactionHistoryOptionDto> getTransactionHistoryOptionDtoList
) {

}
