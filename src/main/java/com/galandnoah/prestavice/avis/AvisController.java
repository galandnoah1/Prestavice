package com.galandnoah.prestavice.avis;

import com.galandnoah.prestavice.avis.dto.AvisResponse;
import com.galandnoah.prestavice.avis.dto.CreateAvisRequest;
import com.galandnoah.prestavice.common.Response;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/avis")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Avis", description = "Gestion des avis et notes des artisans")
public class AvisController {

    private final AvisService avisService;

    @PostMapping
    @Operation(summary = "Créer un avis pour un artisan")
    public ResponseEntity<Response<AvisResponse>> create(@Valid @RequestBody CreateAvisRequest request) {
        log.info("POST /api/v1/avis - création d'un avis");
        return ResponseEntity.status(HttpStatus.CREATED).body(avisService.create(request));
    }

    @GetMapping("/artisan/{artisanId}")
    @Operation(summary = "Récupérer les avis d'un artisan")
    public ResponseEntity<Response<List<AvisResponse>>> getByArtisan(@PathVariable UUID artisanId) {
        log.info("GET /api/v1/avis/artisan/{} - récupération des avis", artisanId);
        return ResponseEntity.ok(avisService.getByArtisan(artisanId));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Récupérer les avis laissés par un utilisateur")
    public ResponseEntity<Response<List<AvisResponse>>> getByUser(@PathVariable UUID userId) {
        log.info("GET /api/v1/avis/user/{} - récupération des avis", userId);
        return ResponseEntity.ok(avisService.getByUser(userId));
    }

    @GetMapping("/artisan/{artisanId}/average")
    @Operation(summary = "Récupérer la note moyenne d'un artisan")
    public ResponseEntity<Response<Double>> getAverageRating(@PathVariable UUID artisanId) {
        log.info("GET /api/v1/avis/artisan/{}/average - calcul note moyenne", artisanId);
        return ResponseEntity.ok(avisService.getAverageRating(artisanId));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un avis")
    public ResponseEntity<Response<Void>> delete(@PathVariable UUID id) {
        log.info("DELETE /api/v1/avis/{} - suppression", id);
        avisService.delete(id);
        return ResponseEntity.ok(Response.<Void>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Avis supprimé avec succès")
                .build());
    }
}