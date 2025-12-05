package com.corporatebanking.gateway.user.dto.GetFromAccount;

import java.util.List;

public record FromAccountDataDto(
        List<FromAccountOptionDto> fromAccountOptions
) {}
