package com.galandnoah.prestavice.artisan.controller;

import com.galandnoah.prestavice.artisan.dto.RegisterArtisanRequest;
import com.galandnoah.prestavice.artisan.dto.RegisterArtisanResponse;
import com.galandnoah.prestavice.artisan.dto.UpdateArtisanRequest;
import com.galandnoah.prestavice.artisan.service.ArtisanService;
import com.galandnoah.prestavice.common.Response;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping(path = "/api/v1/artisans")
@Tag(name = "Artisan API")
public class ArtisanController {
    private final ArtisanService artisanService;

    //REGISTER
    @PostMapping
    @Operation(summary = "Create a new artisan")
    public ResponseEntity<Response<Object>> register(@Valid @RequestBody RegisterArtisanRequest request)
    {
        log.info("POST /api/v1/artisans/ - ");

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(artisanService.register(request));
    }


    @GetMapping("/search")
    @Operation(summary = "Get artisan by city and town")
    public ResponseEntity<?> getArtisanByCityAndService(@Param("city") String city, @Param("service") String service)
    {
        log.info("GET /api/v1/artisans/search - ");
        return ResponseEntity.ok(artisanService.getArtisanByCityAndService(city, service));
    }

    @GetMapping
    @Operation(summary = "Get all artisan")
    public ResponseEntity<?> getAllArtisan()
    {
        log.info("GET /api/v1/artisans/ - ");
        return ResponseEntity.ok(artisanService.getAllArtisan());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get artisan by id")
    public ResponseEntity<?> getArtisanById(@PathVariable UUID id)
    {
        log.info("GET /api/v1/artisans/{id} - ");
        return ResponseEntity.ok(artisanService.getArtisanById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an artisan")
    public ResponseEntity<Response<RegisterArtisanResponse>> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateArtisanRequest request) {
        log.info("PUT /api/v1/artisans/{} - ", id);
        return ResponseEntity.ok(artisanService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an artisan")
    public ResponseEntity<Response<Void>> delete(@PathVariable UUID id) {
        log.info("DELETE /api/v1/artisans/{} - ", id);
        artisanService.delete(id);
        return ResponseEntity.ok(Response.<Void>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Artisan supprimé avec succès")
                .build());
    }
}
