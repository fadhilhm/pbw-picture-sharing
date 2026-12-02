package com.tubes.picturesharing.account;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Account {
    private Integer id;

    @NotBlank(message = "Username is required")
    @Size(max = 30)
    private String username;

    @NotBlank(message = "Name is required")
    @Size(max = 100)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Must be a valid email")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 255, message = "Password must be at least 8 characters")
    private String password;

    @Size(max = 255)
    private String urlPfp;

    @Size(max = 10)
    private String role = "user";

    private boolean isActive = true;

    private Instant createdAt = Instant.now();
}