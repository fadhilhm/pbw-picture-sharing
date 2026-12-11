package com.tubes.picturesharing.post;
import java.time.Instant;
import java.util.List;

import com.tubes.picturesharing.account.Account;
import com.tubes.picturesharing.comment.Comment;
import com.tubes.picturesharing.tag.Tag;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor 
@AllArgsConstructor 
public class Post{
    @NotNull
    private int id;
    @NotNull
    private Account account;
    @NotNull
    private String urlImage;
    @NotNull
    @Size(max=60)
    private String title;
    @NotNull
    @Size(max=120)
    private String description;
    @NotNull 
    private Instant createdAt;
    private List<Tag> tags;
    private List<Comment> comments;
}