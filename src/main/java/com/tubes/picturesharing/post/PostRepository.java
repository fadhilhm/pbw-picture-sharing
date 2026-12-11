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
import com.tubes.picturesharing.account.AccountRepository;

@Repository
public class PostRepository implements EntityRepository<Post> {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private AccountRepository accountRepository;

    @Transactional
    @Override
    public Post save(Post post) {
        String sql = "INSERT INTO posts (account_id, url_image, title, description, created_at) VALUES (?, ?, ?, ?, ?) RETURNING id";
        Integer generatedId = jdbcTemplate.queryForObject(sql, Integer.class, post.getAccount().getId(), post.getUrlImage(), post.getTitle(), post.getDescription(), post.getCreatedAt());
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

    public List<Post> findByAccountId(int accountId){
        String sql="SELECT * FROM posts WHERE account_id = ?";
        return jdbcTemplate.query(sql,this::mapRowToPost,accountId);
    }

    public List<Post> findByKeyword(String keyword){
        String sql="SELECT * FROM posts WHERE title ILIKE ? OR description ILIKE ?";
        return jdbcTemplate.query(sql,this::mapRowToPost,"%"+keyword+"%","%"+keyword+"%");
    }

    @Transactional
    @Override
    public int update(Post updatedPost) {
        String sql="UPDATE posts SET account_id = ?, url_image = ?, title = ?, description = ?, created_at = ? WHERE id = ?";
        return jdbcTemplate.update(sql,
                updatedPost.getAccount().getId(),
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
        Post post=new Post();
        post.setId(rs.getInt("id"));
        post.setAccount(accountRepository.findById(rs.getInt("account_id")).orElse(null));

        post.setUrlImage(rs.getString("url_image"));
        post.setTitle(rs.getString("title"));
        post.setDescription(rs.getString("description"));
        post.setCreatedAt(rs.getTimestamp("created_at").toInstant());
        return post;
    }

    public boolean postLikedByUser(int postId, int accountId){
        String sql="SELECT COUNT(*) FROM likes WHERE post_id = ? and account_id = ?";
        Integer count = jdbcTemplate.queryForObject(sql,Integer.class,postId,accountId);
        return count!=null && count>0;
    }

    public int getViewCount(int postId){
        String sql="SELECT COUNT(*) FROM views WHERE post_id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, postId);
        return count!=null ? count:0;
    }

    public int getLikeCount(int postId){
        String sql= "SELECT COUNT(*) FROM likes WHERE post_id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, postId);
        return count!=null ? count:0;
    }

    public int getCommentCount(int postId){
        Post post = findById(postId).orElse(null);
        if(post.getComments() == null){
            return 0;
        }
        return post.getComments().size();
    }

    public void recordView(int postId, int accountId){
        String sql="INSERT INTO views (account_id, post_id) VALUES (?,?) ON CONFLICT DO NOTHING";
        jdbcTemplate.update(sql,accountId,postId);
    }

    public void addLike(int postId, int accountId){
        String sql= "INSERT INTO likes (account_id,post_id) VALUES (?,?)";
        jdbcTemplate.update(sql,accountId,postId);
    }
    public void removeLike(int postId, int accountId){
        String sql="DELETE FROM likes WHERE account_id = ? AND post_id = ?";
        jdbcTemplate.update(sql,accountId,postId);
    }

    public List<Post> findAllPaginated(int limit, int offset) {
        String sql = "SELECT * FROM posts ORDER BY created_at DESC LIMIT ? OFFSET ?";
        return jdbcTemplate.query(sql, this::mapRowToPost, limit, offset);
    }

    public List<Post> findByKeywordPaginated(String keyword, int limit, int offset) {
        String sql = "SELECT * FROM posts WHERE title ILIKE ? OR description ILIKE ? ORDER BY created_at DESC LIMIT ? OFFSET ?";
        return jdbcTemplate.query(sql, this::mapRowToPost, "%" + keyword + "%", "%" + keyword + "%", limit, offset);
    }

    public List<Post> findByAccountIdPaginated(int accountId, int limit, int offset) {
        String sql = "SELECT * FROM posts WHERE account_id = ? ORDER BY created_at DESC LIMIT ? OFFSET ?";
        return jdbcTemplate.query(sql, this::mapRowToPost, accountId, limit, offset);
    }

    public List<Post> findPostByLikesPaginated(int limit, int offset) {
        String sql= """
                SELECT p.*
                FROM posts p
                LEFT JOIN likes l ON p.id = l.post_id
                GROUP BY p.id
                ORDER BY COUNT(l.id) DESC,p.id DESC
                LIMIT ? OFFSET ?
                """;
        return jdbcTemplate.query(sql,this::mapRowToPost,limit,offset);
    }

    public List<Post> findPostByViewsPaginated(int limit, int offset) {
        String sql= """
                SELECT p.*
                FROM posts p
                LEFT JOIN views v ON p.id = v.post_id
                GROUP BY p.id
                ORDER BY COUNT(v.id) DESC,p.id DESC
                LIMIT ? OFFSET ?
                """;
        return jdbcTemplate.query(sql,this::mapRowToPost,limit,offset);
    }

    public List<Post> findLikedPostsByAccountIdPaginated(int accountId, int limit, int offset) {
        String sql = """
                SELECT p.*
                FROM posts p
                JOIN likes l ON p.id = l.post_id
                WHERE l.account_id = ?
                ORDER BY l.created_at DESC, p.id DESC
                LIMIT ? OFFSET ?
                """;
        return jdbcTemplate.query(sql, this::mapRowToPost, accountId, limit, offset);
    }

    public int countAllPosts() {
        String sql = "SELECT COUNT(*) FROM posts";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class);
        return count != null ? count : 0;
    }

    public int countByKeyword(String keyword){
        String sql="SELECT COUNT(*) FROM posts where title ILIKE ? OR description ILIKE ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class,"%" + keyword + "%", "%" + keyword + "%");
        return count !=null ? count:0;
    }

    public int countByAccountId(int accountId){
        String sql="SELECT COUNT(*) FROM posts WHERE account_id = ?";
        Integer count=jdbcTemplate.queryForObject(sql, Integer.class,accountId);
        return count != null ? count:0;
    }

    public int countLikedPostsByAccountId(int accountId){
        String sql = "SELECT COUNT(*) FROM likes WHERE account_id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, accountId);
        return count != null ? count : 0;
    }
}