package com.galandnoah.prestavice.artisan.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterArtisanResponse {
    private UUID id;
    private String lastname;
    private String firstname;
    private String email;
    private String phoneNumber;
    private String city;
    private String service;
    private String bio;
    @JsonProperty("is_certified")
    private Boolean isCertified;
}
