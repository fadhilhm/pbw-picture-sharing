package com.tubes.picturesharing.post;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import com.tubes.picturesharing.EntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class PostRepository implements EntityRepository<Post> {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Transactional
    @Override
    public Post save(Post post) {
        String sql = "INSERT INTO posts (account_id, url_image, title, description, created_at) VALUES (?, ?, ?, ?, ?) RETURNING id";
        Integer generatedId = jdbcTemplate.queryForObject(sql, Integer.class, post.getAccountId(), post.getUrlImage(), post.getTitle(), post.getDescription(), post.getCreatedAt());
        if (generatedId != null)
            post.setId(generatedId);
        return post;
    }

    @Override
    public Optional<Post> findById(int id) {
        String sql="SELECT * FROM posts WHERE id = ?";
        List<Post> posts= jdbcTemplate.query(sql,this::mapRowToPost,id);
        return posts.size()==0? Optional.empty():Optional.of(posts.get(0));
    }

    public List<Post> findAll() {
        String sql="SELECT * FROM posts";
        return jdbcTemplate.query(sql,this::mapRowToPost);
    }

    public List<Post> findByDescription(String description){
        String sql="SELECT * FROM posts WHERE description ILIKE ?";
        return jdbcTemplate.query(sql,this::mapRowToPost,"%"+description+"%");
    }

    @Transactional
    @Override
    public int update(Post updatedPost) {
        String sql="UPDATE posts SET account_id = ?, url_image = ?, title = ?, description = ?, created_at = ? WHERE id = ?";
        return jdbcTemplate.update(sql,
                updatedPost.getAccountId(),
                updatedPost.getUrlImage(),
                updatedPost.getTitle(),
                updatedPost.getDescription(),
                updatedPost.getCreatedAt(),
                updatedPost.getId()
        );
    }

    @Transactional
    @Override
    public int deleteById(int id) {
        String sql="DELETE FROM posts WHERE id = ?";
        return jdbcTemplate.update(sql,id);
    }

    private Post mapRowToPost(ResultSet rs,int rowNum) throws SQLException {
        return new Post(
                rs.getInt("id"),
                rs.getInt("account_id"),
                rs.getString("url_image"),
                rs.getString("title"),
                rs.getString("description"),
                rs.getTimestamp("created_at").toInstant(),
                rs.getBoolean("liked")
        );
    }
}