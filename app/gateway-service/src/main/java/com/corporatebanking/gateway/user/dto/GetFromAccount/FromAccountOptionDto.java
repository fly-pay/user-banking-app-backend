package com.corporatebanking.gateway.user.dto.GetFromAccount;

public record FromAccountOptionDto(
        Long id,
        String accountNumber,
        double balance
) {
}
