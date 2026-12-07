package com.tubes.picturesharing.post;
import java.time.Instant;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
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
    private int accountId;
    @NotNull
    private String urlImage;
    @NotNull
    @Max(60)
    private String title;
    @NotNull
    @Max(120)
    private String description;
    @NotNull 
    private Instant createdAt;
}