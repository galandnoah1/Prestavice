package com.galandnoah.prestavice.artisan.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateArtisanRequest {
    private String phoneNumber;
    private String city;
    private String service;
    private String bio;
}