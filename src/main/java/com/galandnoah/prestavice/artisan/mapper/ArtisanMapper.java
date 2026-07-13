package com.galandnoah.prestavice.artisan.mapper;

import com.galandnoah.prestavice.artisan.dto.RegisterArtisanResponse;
import com.galandnoah.prestavice.artisan.entity.Artisan;
import com.galandnoah.prestavice.auth.entity.User;
import org.springframework.stereotype.Component;

@Component
public class ArtisanMapper {

    public static RegisterArtisanResponse toResponse(Artisan artisan)
    {
        User user = artisan.getUser();
        return RegisterArtisanResponse.builder()
                .id(artisan.getId())
                .bio(artisan.getBio())
                .lastname(user.getLastname())
                .firstname(user.getFirstname())
                .email(user.getEmail())
                .city(artisan.getCity())
                .service(artisan.getService())
                .phoneNumber(artisan.getPhoneNumber())
                .isCertified(artisan.getIsCertified())
                .build();
    }
}


/**
 *     private UUID id;
 *     private String lastname;
 *     private String firstname;
 *     private String email;
 *     private String phoneNumber;
 *     private String city;
 *     private String service;
 *     private String bio;
 *     @JsonProperty("is_certified")
 *     private Boolean isCertified;
 *
 * */