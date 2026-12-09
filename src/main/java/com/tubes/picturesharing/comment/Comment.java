package com.tubes.picturesharing.comment;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;
import com.tubes.picturesharing.account.Account;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Comment {
    private int id;
    private Account poster;
    private int postId;

    @NotBlank
    @Size(max=150)
    private String text;

    private Instant createdAt;
}


