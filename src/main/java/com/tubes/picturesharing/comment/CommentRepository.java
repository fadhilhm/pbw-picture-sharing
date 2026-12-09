package com.tubes.picturesharing.comment;

import com.tubes.picturesharing.EntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;
import com.tubes.picturesharing.account.AccountRepository;

@Repository
public class CommentRepository implements EntityRepository<Comment> {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired 
    private AccountRepository accountRepository;

    public RowMapper<Comment> rowMapper = (rs, rowNum) -> {
        Comment comment = new Comment();
        Timestamp createdAt = rs.getTimestamp("created_at");

        comment.setId(rs.getInt("id"));
        comment.setPoster(accountRepository.findById(rs.getInt("account_id")).orElse(null));
        comment.setPostId(rs.getInt("post_id"));
        comment.setText(rs.getString("comment"));
        comment.setCreatedAt(createdAt == null ? null : createdAt.toInstant());

        return comment;
    };

    @Transactional
    @Override
    public Comment save(Comment newComment) {
        String sql = """
                INSERT INTO
                    comments (account_id, post_id, comment, created_at)
                VALUES
                    (?, ?, ?, ?)
                RETURNING
                    id
                """;

        Integer generatedId = jdbcTemplate.queryForObject(sql, Integer.class,
                newComment.getPoster().getId(),
                newComment.getPostId(),
                newComment.getText(),
                Timestamp.from(newComment.getCreatedAt())
        );

        if (generatedId != null) {
            newComment.setId(generatedId);
        }

        return newComment;
    }

    @Override
    public Optional<Comment> findById(int id) {
        String sql = "SELECT * FROM comments WHERE id = ?";
        List<Comment> comments = jdbcTemplate.query(sql, rowMapper, id);
        return comments.isEmpty() ? Optional.empty() : Optional.of(comments.getFirst());
    }

    @Override
    public List<Comment> findAll() {
        String sql = "SELECT * FROM comments ORDER BY id";

        return jdbcTemplate.query(sql, rowMapper);
    }

    public List<CommentView> findByPostId(int postId, int limit, int offset, boolean newestFirst) {
        String direction = newestFirst ? "DESC" : "ASC";

        String sql = """
                SELECT c.id, c.account_id, c.post_id, c.comment, c.created_at,
                       a.username, a.url_pfp
                FROM comments c
                JOIN accounts a ON a.id = c.account_id
                WHERE c.post_id = ?
                ORDER BY c.created_at %s, c.id %s
                LIMIT ? OFFSET ?
                """.formatted(direction, direction);

        return jdbcTemplate.query(sql, this::mapRowToCommentView, postId, limit, offset);
    }

    public int countByPostId(int postId) {
        String sql = "SELECT COUNT(*) FROM comments WHERE post_id = ?";

        List<Integer> counts = jdbcTemplate.query(sql, (rs, rowNum) -> rs.getInt(1), postId);
        return counts.get(0);
    }

    public List<CommentView> findReceivedByAccountId(int accountId, int limit, int offset, boolean newestFirst) {
        String direction = newestFirst ? "DESC" : "ASC";

        String sql = """
                SELECT c.id, c.account_id, c.post_id, c.comment, c.created_at,
                       a.username, a.url_pfp
                FROM comments c
                JOIN posts p ON p.id = c.post_id
                JOIN accounts a ON a.id = c.account_id
                WHERE p.account_id = ?
                AND c.account_id <> p.account_id
                ORDER BY c.created_at %s, c.id %s
                LIMIT ? OFFSET ?
                """.formatted(direction, direction);

        return jdbcTemplate.query(sql, this::mapRowToCommentView, accountId, limit, offset);
    }

    public int countReceivedByAccountId(int accountId) {
        String sql = """
                SELECT COUNT(*)
                FROM comments c
                JOIN posts p ON p.id = c.post_id
                WHERE p.account_id = ?
                AND c.account_id <> p.account_id
                """;

        List<Integer> counts = jdbcTemplate.query(sql, (rs, rowNum) -> rs.getInt(1), accountId);
        return counts.get(0);
    }

    @Transactional
    @Override
    public int update(Comment updatedComment) {
        String sql = """
                UPDATE comments
                SET account_id = ?, post_id = ?, comment = ?, created_at = ?
                WHERE id = ?
                """;

        return jdbcTemplate.update(sql,
                updatedComment.getPoster().getId(),
                updatedComment.getPostId(),
                updatedComment.getText(),
                Timestamp.from(updatedComment.getCreatedAt()),
                updatedComment.getId()
        );
    }

    @Transactional
    @Override
    public int deleteById(int id) {
        String sql = "DELETE FROM comments WHERE id = ?";

        return jdbcTemplate.update(sql, id);
    }

    private CommentView mapRowToCommentView(ResultSet rs, int rowNum) throws SQLException {
        Timestamp createdAt = rs.getTimestamp("created_at");

        return new CommentView(
                rs.getInt("id"),
                rs.getInt("account_id"),
                rs.getInt("post_id"),
                rs.getString("username"),
                rs.getString("url_pfp"),
                rs.getString("comment"),
                createdAt == null ? null : createdAt.toInstant()
        );
    }
}