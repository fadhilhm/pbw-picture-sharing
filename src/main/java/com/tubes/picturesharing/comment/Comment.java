package com.tubes.picturesharing.comment;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Comment {
    private int id;
    private int accountId;
    private int postId;

    @NotBlank
    @Size(max=150)
    private String text;

    private Instant createdAt;
}


