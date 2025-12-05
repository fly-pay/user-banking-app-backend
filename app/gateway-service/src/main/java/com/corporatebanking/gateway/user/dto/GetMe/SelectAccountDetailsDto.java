package com.corporatebanking.gateway.user.dto.GetMe;

public record SelectAccountDetailsDto (
        int id,
        String accountNumber,
        double balance
){ }
