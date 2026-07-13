package com.galandnoah.prestavice.auth.mapper;

import com.galandnoah.prestavice.auth.dto.UserResponse;
import com.galandnoah.prestavice.auth.entity.Role;
import com.galandnoah.prestavice.auth.entity.User;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class UserMapper {

    public UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .firstname(user.getFirstname())
                .lastname(user.getLastname())
                .email(user.getEmail())
                .isActive(user.isActive())
                .roles(user.getRoles().stream()
                        .map(Role::getName)
                        .collect(Collectors.toList()))
                .build();
    }
}