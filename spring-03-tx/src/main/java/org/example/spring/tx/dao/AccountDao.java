package org.example.spring.tx.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class AccountDao {

    @Autowired
    JdbcTemplate jdbcTemplate;

    public int buyBook(String username, BigDecimal balance) {
        String sql = "UPDATE saler1.account  SET balance=balance-? WHERE username=?;";
        return jdbcTemplate.update(sql, balance, username);
    }
}
