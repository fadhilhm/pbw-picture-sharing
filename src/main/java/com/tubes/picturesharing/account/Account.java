package com.tubes.picturesharing.account;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Account {
    @NotNull
    private int id;

    @NotNull
    @Max(30)
    private String username;

    @NotNull
    @Max(100)
    private String name;

    @NotNull
    @Max(80)
    private String email;

    @NotNull
    @Max(50)
    private String password;

    @NotNull
    @Max(50)
    private String urlPfp;

    @NotNull
    @Max(10)
    private String role;

    @NotNull
    private boolean isActive;

    @NotNull
    private Instant createdAt;
}