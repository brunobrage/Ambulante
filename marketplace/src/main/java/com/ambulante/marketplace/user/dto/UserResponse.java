package com.ambulante.marketplace.user.dto;


import com.ambulante.marketplace.user.Role;

public record UserResponse(
    Long id,
    String email,
    Role role
) {}
