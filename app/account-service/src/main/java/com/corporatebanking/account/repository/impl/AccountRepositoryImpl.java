package com.corporatebanking.account.repository.impl;

import com.corporatebanking.account.dto.AccountDto;
import com.corporatebanking.account.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class AccountRepositoryImpl implements AccountRepository {

    @Autowired  // Let Spring auto-wire JdbcTemplate
    private JdbcTemplate jdbcTemplate;

    private static final String FIND_ALL_QUERY = """
        SELECT account_id, account_number, account_type, balance, currency, 
               customer_id, customer_name, status, created_at, updated_at 
        FROM accounts
        WHERE status != 'DELETED'
        ORDER BY created_at DESC
        """;

    private static final String FIND_BY_ID_QUERY = """
        SELECT account_id, account_number, account_type, balance, currency, 
               customer_id, customer_name, status, created_at, updated_at 
        FROM accounts 
        WHERE account_id = ? AND status != 'DELETED'
        """;

    @Override
    public List<AccountDto> findAll() {
        return jdbcTemplate.query(FIND_ALL_QUERY, new AccountRowMapper());
    }

    @Override
    public Optional<AccountDto> findById(String accountId) {
        List<AccountDto> accounts = jdbcTemplate.query(FIND_BY_ID_QUERY, new AccountRowMapper(), accountId);
        return accounts.isEmpty() ? Optional.empty() : Optional.of(accounts.get(0));
    }

    private static class AccountRowMapper implements RowMapper<AccountDto> {
        @Override
        public AccountDto mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new AccountDto(
                    rs.getString("account_id"),
                    rs.getString("account_number"),
                    rs.getString("account_type"),
                    rs.getBigDecimal("balance"),
                    rs.getString("currency"),
                    rs.getString("customer_id"),
                    rs.getString("customer_name"),
                    rs.getString("status"),
                    rs.getTimestamp("created_at").toLocalDateTime(),
                    rs.getTimestamp("updated_at").toLocalDateTime()
            );
        }
    }
}