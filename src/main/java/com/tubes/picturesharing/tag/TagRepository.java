
package com.tubes.picturesharing.tag;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.tubes.picturesharing.EntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class TagRepository implements EntityRepository<Tag> {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Transactional
    @Override
    public Tag save(Tag tag) {
        String sql = """
                INSERT INTO tags (name, is_active)
                VALUES (?, ?)
                RETURNING id
                """;

        Integer generatedId = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                tag.getName(),
                tag.getActive());

        if (generatedId != null) {
            tag.setId(generatedId);
        }

        return tag;
    }

    @Override
    public Optional<Tag> findById(int id) {
        String sql = "SELECT * FROM tags WHERE id = ?";

        List<Tag> tags = jdbcTemplate.query(sql, this::tagRowMapper, id);

        return tags.isEmpty()
                ? Optional.empty()
                : Optional.of(tags.get(0));
    }

    public List<Tag> findByPostId(int postId) {
        String sql = """
                SELECT
                    t.id,
                    t.name,
                    t.is_active
                FROM tags t
                JOIN has_tag ht ON ht.tag_id = t.id
                WHERE ht.post_id = ?
                AND t.is_active = TRUE
                ORDER BY LOWER(t.name) ASC
                """;

        return jdbcTemplate.query(
                sql,
                this::tagRowMapper,
                postId);
    }

    @Override
    public List<Tag> findAll() {
        String sql = "SELECT * FROM tags WHERE is_active=TRUE";

        return jdbcTemplate.query(sql, this::tagRowMapper);
    }

    public List<Tag> find(String name, int limit , int offset) {
        String sql = "SELECT * FROM tags WHERE name ILIKE ? ORDER BY id LIMIT ? OFFSET ?";

        return jdbcTemplate.query(
                sql,
                this::tagRowMapper,
                "%" + name.trim() + "%", limit, offset);
    }

    // Retrieve popular tags based on the number of posts using each tag.
    public List<Tag> findPopularTags(int limit) {

        String sql = """
                SELECT
                    t.id,
                    t.name,
                    t.is_active
                FROM tags t
                JOIN has_tag ht ON ht.tag_id = t.id
                WHERE t.is_active = TRUE
                GROUP BY t.id, t.name, t.is_active
                ORDER BY
                    COUNT(DISTINCT ht.post_id) DESC,
                    LOWER(t.name) ASC
                LIMIT ?
                """;

        return jdbcTemplate.query(
                sql,
                this::tagRowMapper,
                limit);
    }

    // Search for active tags by their name.
    // ILIKE allows case-insensitive searching.
    public List<Tag> searchActiveByName(String keyword) {

        String sql = """
                SELECT *
                FROM tags
                WHERE is_active = TRUE
                AND name ILIKE ?
                ORDER BY LOWER(name) ASC
                """;

        return jdbcTemplate.query(
                sql,
                this::tagRowMapper,
                "%" + keyword + "%");
    }

    @Transactional
    @Override
    public int update(Tag tag) {
        String sql = """
                UPDATE tags
                SET name = ?, is_active = ?
                WHERE id = ?
                """;

        return jdbcTemplate.update(
                sql,
                tag.getName(),
                tag.getActive(),
                tag.getId());
    }

    @Transactional
    @Override
    public int deleteById(int id) {
        String sql = "DELETE FROM tags WHERE id = ?";

        return jdbcTemplate.update(sql, id);
    }

    private Tag tagRowMapper(ResultSet rs, int rowNum)
            throws SQLException {

        return new Tag(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getObject("is_active", Boolean.class));
    }

    private TagStatistic tagStatisticRowMapper(ResultSet rs, int rowNum) throws SQLException {
        return new TagStatistic(
            rs.getString("name"),
            rs.getInt("total_posts")
        );
    }

    public int count(String keyword){
        String sql = """
                SELECT COUNT(*)
                FROM tags
                WHERE name ILIKE ?;
                """;
        Integer result = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                "%" + (keyword == null ? "" : keyword.trim()) + "%"
        );
        return result == null ? 0: result;
    }
    public Optional <Tag> findByName(String name) {
        String sql = """
                SELECT *
                FROM tags
                WHERE name ILIKE ?;
                """;

        List<Tag> tags = jdbcTemplate.query(sql, this::tagRowMapper, name);
        return tags.isEmpty() ? Optional.empty() : Optional.of(tags.getFirst());
    }

    public void addTagToPost(int postId,int tagId){
        String sql="INSERT INTO has_tag (post_id,tag_id) VALUES (?,?) ON CONFLICT DO NOTHING";
        jdbcTemplate.update(sql,postId,tagId);
    }

    public void deleteTagsByPostId(int postId){
        String sql= "DELETE FROM has_tag WHERE post_id=?";
        jdbcTemplate.update(sql,postId);
    }

    public List<TagStatistic> findStatistic() {
        String sql = """
                SELECT
                    name,
                    COUNT(tag_id) AS total_posts
                FROM tags
                JOIN has_tag ON id = tag_id
                GROUP BY id
                ORDER BY total_posts DESC
                LIMIT 5
                """;

        return jdbcTemplate.query(sql, this::tagStatisticRowMapper);
    }
    @Transactional
    public int deleteTagAssociation(int tagId){
        String sql = "DELETE FROM has_tag WHERE tag_id = ?";
        return jdbcTemplate.update(sql, tagId);

    }
}
