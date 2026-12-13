package com.tubes.picturesharing.post;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.tubes.picturesharing.EntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.tubes.picturesharing.account.AccountRepository;
import com.tubes.picturesharing.comment.CommentRepository;

@Repository
public class PostRepository implements EntityRepository<Post> {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private CommentRepository commentRepository;

    @Transactional
    @Override
    public Post save(Post post) {
        String sql = """
        INSERT INTO posts (account_id, url_image, title, description, created_at) 
        VALUES (?, ?, ?, ?, ?) 
        RETURNING id
        """;
        Integer generatedId = jdbcTemplate.queryForObject(sql,
                Integer.class,
                post.getAccount().getId(),
                post.getUrlImage(),
                post.getTitle(),
                post.getDescription(), Timestamp.from(post.getCreatedAt())
        );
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

    public List<Post> findByAccountId(int accountId){
        String sql="SELECT * FROM posts WHERE account_id = ?";
        return jdbcTemplate.query(sql,this::mapRowToPost,accountId);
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
                Timestamp.from(updatedPost.getCreatedAt()),
                updatedPost.getId()
        );
    }

    @Transactional
    @Override
    public int deleteById(int id) {
        String sql="DELETE FROM posts WHERE id = ?";
        jdbcTemplate.update("DELETE FROM likes WHERE post_id = ?", id);
        jdbcTemplate.update("DELETE FROM views WHERE post_id = ?", id);
        jdbcTemplate.update("DELETE FROM has_tag WHERE post_id = ?", id);
        jdbcTemplate.update("DELETE FROM comments WHERE post_id = ?", id);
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
        if (post!=null){
            return commentRepository.countByPostId(postId);
        }
        return 0;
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

    public List<Post> find(PostCriteria criteria, String sort, int limit, int offset) {
        List<Object> parameter = new ArrayList<>();
        String whereCondition = createCondition(criteria, parameter);

        String sortCondition;
        if (sort.equals("views")){
            sortCondition="ORDER BY (SELECT COUNT(*) FROM views v WHERE v.post_id=p.id) DESC, p.id DESC\n";
        }
        else if(sort.equals("likes")){
            sortCondition="ORDER BY (SELECT COUNT(*) FROM likes l WHERE l.post_id=p.id) DESC, p.id DESC\n";
        }
        else{
            sortCondition="ORDER BY p.created_at DESC, p.id DESC\n";
        }

        String sql = """
                SELECT p.*
                FROM posts p
                JOIN accounts a ON p.account_id = a.id
                """ + whereCondition + sortCondition+ """
                LIMIT ? OFFSET ?
                """;

        parameter.add(limit);
        parameter.add(offset);
        return jdbcTemplate.query(sql, this::mapRowToPost, parameter.toArray());
    }

    public int count(PostCriteria criteria) {
        List<Object> parameter = new ArrayList<>();
        String whereCondition = createCondition(criteria, parameter);

        String sql = """
                SELECT COUNT(*)
                FROM posts p
                JOIN accounts a ON p.account_id = a.id
                """ + whereCondition;

        Integer total = jdbcTemplate.queryForObject(sql, Integer.class, parameter.toArray());
        return total != null ? total : 0;
    }

    private String createCondition(PostCriteria criteria, List<Object> parameter) {
        List<String> conditions = new ArrayList<>();

        for (String username : criteria.getUsernames()) {
            conditions.add("a.username ILIKE ?");
            parameter.add("%" + username + "%");
        }

        for (String tag : criteria.getTags()) {
            conditions.add("""
                    p.id IN (
                        SELECT ht.post_id
                        FROM has_tag ht
                        JOIN tags t ON ht.tag_id = t.id
                        WHERE t.is_active = TRUE 
                        AND t.name ILIKE ?)
                    """);
            parameter.add("%" + tag + "%");
        }

        for (String keyword : criteria.getKeywords()) {
            conditions.add("(p.title ILIKE ? OR p.description ILIKE ? OR a.name ILIKE ?)");
            String pattern = "%" + keyword + "%";
            parameter.add(pattern);
            parameter.add(pattern);
            parameter.add(pattern);
        }

        if (conditions.isEmpty()) {
            return "";
        }

        return "WHERE " + String.join(" AND ", conditions) + "\n";
    }

    public int countByAccountId(int accountId){
        String sql="SELECT COUNT(*) FROM posts WHERE account_id = ?";
        Integer count=jdbcTemplate.queryForObject(sql, Integer.class,accountId);
        return count != null ? count:0;
    }

    public List<Post> findByAccountIdPaginated(int accountId, int limit, int offset) {
        String sql = "SELECT * FROM posts WHERE account_id = ? ORDER BY created_at DESC LIMIT ? OFFSET ?";
        return jdbcTemplate.query(sql, this::mapRowToPost, accountId, limit, offset);
    }
}