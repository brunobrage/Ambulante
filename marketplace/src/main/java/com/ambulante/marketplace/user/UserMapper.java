package com.ambulante.marketplace.user;

import com.ambulante.marketplace.user.dto.UserResponse;

public class UserMapper {

    public static UserResponse toResponse(User user) {
        return new UserResponse(
            user.getId(),
            user.getEmail(),
            user.getRole()
        );
    }
}