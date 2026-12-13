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

    private RowMapper<Account> accountRowMapper = (rs, rowNum) -> {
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

    private RowMapper<AccountStatistic> accountStatisticRowMapper = (rs, rowNum) -> {
        AccountStatistic accountStatistic = new AccountStatistic();

        accountStatistic.setTotalPosts(rs.getInt("total_posts"));
        accountStatistic.setTotalViews(rs.getInt("total_views"));
        accountStatistic.setLikesReceived(rs.getInt("likes_received"));
        accountStatistic.setCommentsReceived(rs.getInt("likes_received"));
        accountStatistic.setLikesGiven(rs.getInt("likes_given"));
        accountStatistic.setTopTag(rs.getString("top_tag"));

        return accountStatistic;
    };

    @Transactional
    @Override
    public Account save(Account newAccount) {
        String sql = """
                INSERT INTO
                    accounts (username, name, email, password, url_pfp, is_active, created_at, role)
                VALUES 
                    (?, ?, ?, ?, ?, ?, ?, ?)
                RETURNING
                    id
                """;

        Integer generatedId = jdbcTemplate.queryForObject(sql,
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

        newAccount.setId(generatedId);
        return newAccount;
    }

    @Override
    public Optional<Account> findById(int id) {
        String sql = """
                SELECT * 
                FROM accounts
                WHERE id = ?
                """;

        List<Account> accounts = jdbcTemplate.query(sql, accountRowMapper, id);
        return accounts.isEmpty() ? Optional.empty() : Optional.of(accounts.getFirst());
    }

    @Override
    public List<Account> findAll() {
        String sql = """
                SELECT * 
                FROM accounts
                ORDER BY id
                """;

        return jdbcTemplate.query(sql, accountRowMapper);
    }

    public List<Account> find(String query, int limit, int offset) {
        if (query == null) query = "";
        String sql = """
                SELECT *
                FROM accounts
                WHERE (username ILIKE ? OR name ILIKE ?)
                ORDER BY id
                LIMIT ? OFFSET ?
                """;

        String pattern = "%" + query.trim() + "%";
        return jdbcTemplate.query(sql, accountRowMapper, pattern, pattern, limit, offset);
    }

    public Optional<Account> findByUsername(String username) {
        String sql = """
                SELECT * 
                FROM accounts
                WHERE username ILIKE ? 
                AND is_active = TRUE
                """;

        List<Account> accounts = jdbcTemplate.query(sql, accountRowMapper, username);
        return accounts.isEmpty() ? Optional.empty() : Optional.of(accounts.getFirst());
    }

    public Optional<Account> findByEmail(String email) {
        String sql = """
                SELECT * 
                FROM accounts
                WHERE email ILIKE ? 
                AND is_active = TRUE
                """;

        List<Account> accounts = jdbcTemplate.query(sql, accountRowMapper, email);
        return accounts.isEmpty() ? Optional.empty() : Optional.of(accounts.getFirst());
    }

    public List<Account> findByName(String name) {
        String pattern = "%" + name + "%";

        String sql = """
                SELECT * 
                FROM accounts
                WHERE name ILIKE ? 
                AND is_active = TRUE
                """;

        return jdbcTemplate.query(sql, accountRowMapper, pattern);
    }

    public List<Account> findByRole(String query, String role, int limit, int offset) {
        if (query == null) query = "";
        String sql = """
                SELECT *
                FROM accounts
                WHERE (username ILIKE ? OR name ILIKE ?)
                AND role = ?
                ORDER BY id
                LIMIT ? OFFSET ?
                """;

        String pattern = "%" + query.trim() + "%";
        return jdbcTemplate.query(sql, accountRowMapper, pattern, pattern, role, limit, offset);
    }

    @Transactional
    @Override
    public int update(Account updatedAccount) {
        String sql = """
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

        return jdbcTemplate.update(sql,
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
        String sql = """
                DELETE FROM accounts
                WHERE id = ?
                """;
        jdbcTemplate.update("DELETE FROM likes WHERE account_id = ?", id);
        jdbcTemplate.update("DELETE FROM views WHERE account_id = ?", id);
        jdbcTemplate.update("DELETE FROM comments WHERE account_id = ?", id);
        return jdbcTemplate.update(sql, id);
    }

    public int count(String query) {
        if (query == null) query = "";

        String sql = """
                SELECT COUNT(*)
                FROM accounts
                WHERE (username ILIKE ? OR name ILIKE ?)
                """;

        String pattern = "%" + query.trim() + "%";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, pattern, pattern);
        return count == null ? 0 : count;
    }

    public int countWithRole(String query, String role) {
        if (query == null) query = "";

        String sql = """
                SELECT COUNT(*)
                FROM accounts
                WHERE (username ILIKE ? OR name ILIKE ?)
                AND role = ?
                """;

        String pattern = "%" + query.trim() + "%";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, pattern, pattern, role);
        return count == null ? 0 : count;
    }

    public AccountStatistic findStatisticById(int id) {
        String sql = """
                SELECT
                    (SELECT COUNT(*) FROM posts WHERE account_id = ?) AS total_posts,
                    (SELECT COUNT(*) FROM views v JOIN posts p ON v.post_id = p.id WHERE p.account_id = ?) AS total_views,
                    (SELECT COUNT(*) FROM likes l JOIN posts p ON l.post_id = p.id WHERE p.account_id = ?) AS likes_received,
                    (SELECT COUNT(*) FROM comments c JOIN posts p ON c.post_id = p.id WHERE p.account_id = ?) AS comments_received,
                    (SELECT COUNT(*) FROM likes WHERE account_id = ?) AS likes_given,
                    (SELECT t.name
                     FROM tags t
                     JOIN has_tag ht ON ht.tag_id = t.id
                     JOIN posts p ON ht.post_id = p.id
                     WHERE p.account_id = ? AND t.is_active = TRUE
                     GROUP BY t.id, t.name
                     ORDER BY COUNT(*) DESC, LOWER(t.name) ASC
                     LIMIT 1) AS top_tag
                """;

        return jdbcTemplate.queryForObject(sql, accountStatisticRowMapper, id, id, id, id, id, id);
    }
}
