package com.galandnoah.prestavice.avis;

import com.galandnoah.prestavice.artisan.repository.ArtisanRepository;
import com.galandnoah.prestavice.auth.repository.UserRepository;
import com.galandnoah.prestavice.avis.dto.AvisResponse;
import com.galandnoah.prestavice.avis.dto.CreateAvisRequest;
import com.galandnoah.prestavice.avis.entity.Avis;
import com.galandnoah.prestavice.common.Response;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AvisService {

    private final AvisRepository avisRepository;
    private final ArtisanRepository artisanRepository;
    private final UserRepository userRepository;
    private final AvisMapper avisMapper;

    // CREATE AVIS
    @Transactional
    public Response<AvisResponse> create(CreateAvisRequest request) {
        log.info("Création d'un avis pour l'artisan {}", request.getArtisanId());

        if (avisRepository.existsByArtisanIdAndUserId(request.getArtisanId(), request.getUserId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Vous avez déjà laissé un avis pour cet artisan");
        }

        Avis avis = avisMapper.toEntity(request);
        Avis saved = avisRepository.save(avis);
        log.info("Avis {} créé avec succès", saved.getId());

        return Response.<AvisResponse>builder()
                .responseCode(HttpStatus.CREATED.value())
                .responseMessage("Avis créé avec succès")
                .data(avisMapper.toResponse(saved))
                .build();
    }
    // GET AVIS BY ARTISAN
    @Transactional
    public Response<List<AvisResponse>> getByArtisan(UUID artisanId) {
        List<AvisResponse> data = avisRepository.findByArtisanId(artisanId)
                .stream()
                .map(avisMapper::toResponse)
                .toList();

        return Response.<List<AvisResponse>>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Avis récupérés avec succès")
                .data(data)
                .totalData((long) data.size())
                .build();
    }

    // GET AVIS BY USER
    @Transactional
    public Response<List<AvisResponse>> getByUser(UUID userId) {
        List<AvisResponse> data = avisRepository.findByUserId(userId)
                .stream()
                .map(avisMapper::toResponse)
                .toList();

        return Response.<List<AvisResponse>>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Avis récupérés avec succès")
                .data(data)
                .totalData((long) data.size())
                .build();
    }

    // GET AVERAGE RATING FOR ARTISAN
    public Response<Double> getAverageRating(UUID artisanId) {
        Double average = avisRepository.findAverageRatingByArtisanId(artisanId);

        return Response.<Double>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Note moyenne calculée avec succès")
                .data(average != null ? average : 0.0)
                .build();
    }

    // DELETE AVIS
    public void delete(UUID id) {
        if (!avisRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Avis introuvable");
        }
        avisRepository.deleteById(id);
        log.info("Avis {} supprimé", id);
    }
}