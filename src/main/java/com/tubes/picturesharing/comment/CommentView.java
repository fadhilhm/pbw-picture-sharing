package com.tubes.picturesharing.comment;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CommentView {
    private int id;
    private int accountId;
    private int postId;
    private String username;
    private String urlPfp;
    private String text;
    private Instant createdAt;
}