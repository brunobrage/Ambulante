package com.ambulante.marketplace.auth.dto;
import  com.ambulante.marketplace.user.Role;


import jakarta.validation.constraints.*;

public record RegisterRequest(

    @Email
    @NotBlank
    String email,

    @Size(min = 6, message = "Senha deve ter no mínimo 6 caracteres")
    String password,

    @NotNull
    Role role
) {}
