package com.galandnoah.prestavice.auth.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.galandnoah.prestavice.auth.entity.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponse {
    private UUID id;
    private String lastname;
    private String firstname;
    private String email;

    @JsonProperty("is_active")
    private Boolean isActive;

    private List<UserRole> roles;
}
