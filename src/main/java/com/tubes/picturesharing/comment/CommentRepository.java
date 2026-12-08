package com.tubes.picturesharing.comment;

import com.tubes.picturesharing.EntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository 
public class CommentRepository implements EntityRepository<Comment> {
    @Autowired 
    private JdbcTemplate jdbcTemplate;

    public RowMapper<Comment> rowMapper = (rs, rowNum) -> {
        Comment comment = new Comment();

        comment.setAccountId(rs.getInt("account_id"));
        comment.setPostId(rs.getInt("post_id"));
        comment.setText(rs.getString("text"));
        comment.setCreatedAt(rs.getTimestamp("created_at").toInstant());
        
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
                """;

        Integer generatedId = jdbcTemplate.queryForObject(sql, Integer.class,
                newComment.getAccountId(),
                newComment.getPostId(),
                newComment.getText(),
                newComment.getCreatedAt()
        );

        if (generatedId != null) {
            newComment.setAccountId(generatedId);
        }

        return newComment;
    }

    @Override
    public Optional<Comment> findById(int id) {
        String sql = "SELECT * FROM comments WHERE id = ?";
        List<Comment> comments = jdbcTemplate.query(sql, rowMapper, id);
        return comments.isEmpty() ? Optional.empty() : Optional.of(comments.getFirst());
    }

    public List<Comment> findAll() {
        String sql = "SELECT * FROM comments";

        return jdbcTemplate.query(sql, rowMapper);
    }

    public List<Comment> findByPostId(int postId, int page, int size, boolean newestFirst){
        String direction = newestFirst ? "DESC" : "ASC";
        int offset = (page-1)*size;

        String sql = "SELECT * FROM COMMENTS" + "WHERE post_id = ?"
        + "ORDER BY created_at" + direction + ", account_id "
        + "LIMIT ? OFFSET ?";

        return jdbcTemplate.query(sql, rowMapper, postId, size, offset);
    }

    public int counterByPostId(int postId){
        String sql = "SELECT COUNT(*) FROM comments WHERE post_id = ?";

        List<Integer> counts = jdbcTemplate.query(sql, (rs, rowNum) -> rs.getInt(1), postId);
        return counts.get(0);
    }

    @Transactional
    @Override
    public int update(Comment updatedComment) {
        String sql = """
               UPDATE comments 
               SET account_id = ?, post_id = ?, comment = ?, created_at = ?
               """;

        return jdbcTemplate.update(sql,
                updatedComment.getAccountId(),
                updatedComment.getPostId(),
                updatedComment.getText(),
                updatedComment.getCreatedAt()
                );
    }

    @Transactional
    @Override
    public int deleteById(int id) {
        String sql = "DELETE FROM comments WHERE id = ?";

        return jdbcTemplate.update(sql, id);
    }
}
