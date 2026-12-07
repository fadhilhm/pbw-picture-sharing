package com.tubes.picturesharing.account;

import com.tubes.picturesharing.EntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.*;

@Repository
public class AccountRepository implements EntityRepository<Account> {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public RowMapper<Account> rowMapper = (rs, rowNum) -> {
        Account account = new Account();

        account.setId(rs.getInt("id"));
        account.setUsername(rs.getString("username"));
        account.setName(rs.getString("name"));
        account.setEmail(rs.getString("email"));
        account.setPassword(rs.getString("password"));
        account.setUrlPfp(rs.getString("url_pfp"));
        account.setActive(rs.getBoolean("is_active"));
        account.setRole(rs.getString("role"));
        account.setCreatedAt(rs.getTimestamp("created_at").toInstant());

        return account;
    };

    @Transactional
    @Override
    public Account save(Account newAccount) {
        String query = """
                INSERT INTO
                    accounts (username, name, email, password, url_pfp, is_active, created_at, role)
                VALUES 
                    (?, ?, ?, ?, ?, ?, ?, ?)
                RETURNING
                    id
                """;

        Integer generatedId = jdbcTemplate.queryForObject(query,
                Integer.class,
                newAccount.getUsername().toLowerCase(),
                newAccount.getName(),
                newAccount.getEmail().toLowerCase(),
                newAccount.getPassword(),
                newAccount.getUrlPfp(),
                newAccount.isActive(),
                Timestamp.from(newAccount.getCreatedAt()),
                newAccount.getRole()
        );

        if (generatedId != null) {
            newAccount.setId(generatedId);
        }

        return newAccount;
    }

    public Optional<Account> findById(int id) {
        List<Account> accounts = null;

        String query = """
                SELECT * 
                FROM accounts
                WHERE id = ?
                """;

        accounts = jdbcTemplate.query(query, rowMapper, id);

        return accounts.isEmpty() ? Optional.empty() : Optional.of(accounts.getFirst());
    }

    public List<Account> findAll() {
        List<Account> accounts = null;

        String query = """
                SELECT * 
                FROM accounts
                ORDER BY id
                """;

        accounts = jdbcTemplate.query(query, rowMapper);

        return accounts;
    }

    public List<Account> findLikeUsername(String username) {
        List<Account> accounts = null;
        String parameter = "%" + username + "%";

        String query = """
                SELECT * 
                FROM accounts
                WHERE LOWER(username) 
                ILIKE LOWER(?) AND is_active = TRUE
                """;

        accounts = jdbcTemplate.query(query, rowMapper, parameter);

        return accounts;
    }

    public List<Account> findLikeName(String name) {
        List<Account> accounts = null;
        String parameter = "%" + name + "%";

        String query = """
                SELECT * 
                FROM accounts
                WHERE LOWER(name) 
                ILIKE LOWER(?) AND is_active = TRUE
                """;

        accounts = jdbcTemplate.query(query, rowMapper, parameter);

        return accounts;
    }

    public Optional<Account> findByUsername(String username) {
        List<Account> accounts = null;

        String query = """
                SELECT * 
                FROM accounts
                WHERE LOWER(username) 
                LIKE LOWER(?) AND is_active = TRUE
                """;

        accounts = jdbcTemplate.query(query, rowMapper, username);

        return accounts.isEmpty() ? Optional.empty() : Optional.of(accounts.getFirst());
    }

    public Optional<Account> findByEmail(String email) {
        List<Account> accounts = null;

        String query = """
                SELECT * 
                FROM accounts
                WHERE LOWER(email) 
                LIKE LOWER(?) AND is_active = TRUE
                """;

        accounts = jdbcTemplate.query(query, rowMapper, email);

        return accounts.isEmpty() ? Optional.empty() : Optional.of(accounts.getFirst());
    }

    public List<Account> findByName(String name) {
        List<Account> accounts = null;
        String parameter = "%" + name + "%";

        String query = """
                SELECT * 
                FROM accounts
                WHERE name 
                ILIKE ? AND is_active = TRUE
                """;

        accounts = jdbcTemplate.query(query, rowMapper, parameter);

        return accounts;
    }

    public List<Account> findByRole(String role) {
        List<Account> accounts = null;

        String[] roles = {"admin", "user"};
        if (!Arrays.asList(roles).contains(role)) return new ArrayList<>();

        String query = """
                SELECT * 
                FROM accounts
                WHERE role = ? AND is_active = TRUE
                """;

        accounts = jdbcTemplate.query(query, rowMapper, role);

        return accounts;
    }

    @Transactional
    @Override
    public int update(Account updatedAccount) {
        String query = """
                UPDATE accounts
                SET 
                    username = ?,
                    name = ?,
                    email = ?,
                    password = ?,
                    url_pfp = ?,
                    is_active = ?,
                    role = ?
                WHERE
                    id = ?
                """;

        return jdbcTemplate.update(query,
                updatedAccount.getUsername().toLowerCase(),
                updatedAccount.getName(),
                updatedAccount.getEmail().toLowerCase(),
                updatedAccount.getPassword(),
                updatedAccount.getUrlPfp(),
                updatedAccount.isActive(),
                updatedAccount.getRole(),
                updatedAccount.getId()
        );
    }

    @Transactional
    @Override
    public int deleteById(int id) {
        String query = """
                DELETE FROM accounts
                WHERE id = ?
                """;

        return jdbcTemplate.update(query, id);
    }
}
