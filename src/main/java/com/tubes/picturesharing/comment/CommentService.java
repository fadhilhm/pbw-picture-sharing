package com.tubes.picturesharing.comment;

import com.tubes.picturesharing.PageResult;
import com.tubes.picturesharing.account.Account;

import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class CommentService {
    private static final int COMMENTS_PER_PAGE = 10;
    private static final int MAX_COMMENT_LENGTH = 150;

    private final CommentRepository commentRepository;

    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    public PageResult<CommentView> getCommentsForPost(int postId, int page, boolean newestFirst) {
        int total = commentRepository.countByPostId(postId);
        PageResult<CommentView> result = PageResult.of(page, COMMENTS_PER_PAGE, total);

        return result.withContent(
            // (fixes out of range pages)
            commentRepository.findByPostId(postId, result.getLimit(), result.getOffset(), newestFirst));
    }

    public PageResult<CommentView> getReceivedComments(Account poster, int page, boolean newestFirst) {
        int accountId = poster.getId();
        int total = commentRepository.countReceivedByAccountId(accountId);
        PageResult<CommentView> result = PageResult.of(page, COMMENTS_PER_PAGE, total);

        return result.withContent(
                commentRepository.findReceivedByAccountId(accountId, result.getLimit(), result.getOffset(), newestFirst));
    }

    public Comment addComment(Account poster, int postId, String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Comment cannot be empty");
        }

        String trimmed = text.trim();
        if (trimmed.length() > MAX_COMMENT_LENGTH) {
            throw new IllegalArgumentException("Comment cannot be longer than " + MAX_COMMENT_LENGTH + " characters");
        }

        Comment comment = new Comment(0, poster, postId, trimmed, Instant.now());
        return commentRepository.save(comment);
    }
}