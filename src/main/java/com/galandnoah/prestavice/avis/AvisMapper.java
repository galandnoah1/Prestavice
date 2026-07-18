package com.galandnoah.prestavice.avis;

import com.galandnoah.prestavice.artisan.entity.Artisan;
import com.galandnoah.prestavice.artisan.repository.ArtisanRepository;
import com.galandnoah.prestavice.auth.entity.User;
import com.galandnoah.prestavice.auth.repository.UserRepository;
import com.galandnoah.prestavice.avis.dto.AvisResponse;
import com.galandnoah.prestavice.avis.dto.CreateAvisRequest;
import com.galandnoah.prestavice.avis.entity.Avis;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
@RequiredArgsConstructor
public class AvisMapper {

    private final ArtisanRepository artisanRepository;
    private final UserRepository userRepository;

    public Avis toEntity(CreateAvisRequest request) {
        Artisan artisan = artisanRepository.findById(request.getArtisanId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Artisan introuvable"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Utilisateur introuvable"));

        return Avis.builder()
                .rating(request.getRating())
                .comment(request.getComment())
                .artisan(artisan)
                .user(user)
                .build();
    }

    public AvisResponse toResponse(Avis avis) {
        Artisan artisan = avis.getArtisan();
        User artisanUser = artisan.getUser();

        return AvisResponse.builder()
                .id(avis.getId())
                .rating(avis.getRating())
                .comment(avis.getComment())
                .artisanId(artisan.getId())
                .artisanFirstname(artisanUser.getFirstname())
                .artisanLastname(artisanUser.getLastname())
                .artisanService(artisan.getService())
                .userId(avis.getUser().getId())
                .username(avis.getUser().getFirstname() + " " + avis.getUser().getLastname())
                .createdAt(avis.getCreatedAt())
                .build();
    }
}