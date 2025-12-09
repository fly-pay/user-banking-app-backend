package com.corporatebanking.account.repository;

import com.corporatebanking.account.dto.AccountDto;
import java.util.List;
import java.util.Optional;

public interface AccountRepository {
    List<AccountDto> findAll();
    Optional<AccountDto> findById(String accountId);
}