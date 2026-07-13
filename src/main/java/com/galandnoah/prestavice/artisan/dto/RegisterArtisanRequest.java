package com.galandnoah.prestavice.artisan.dto;

import com.galandnoah.prestavice.auth.dto.RegisterRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterArtisanRequest {
    private RegisterRequest user;
    private String phoneNumber;
    private String city;
    private String service;
    private String bio;
}
