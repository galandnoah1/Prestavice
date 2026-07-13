package com.galandnoah.prestavice.artisan.controller;

import com.galandnoah.prestavice.artisan.dto.RegisterArtisanRequest;
import com.galandnoah.prestavice.artisan.service.ArtisanService;
import com.galandnoah.prestavice.common.Response;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping(path = "/api/v1/artisans")
public class ArtisanController {
    private final ArtisanService artisanService;

    //REGISTER
    @PostMapping
    public ResponseEntity<Response<Object>> register(@Valid @RequestBody RegisterArtisanRequest request)
    {
        log.info("POST /api/v1/artisans/ - ");

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(artisanService.register(request));
    }
}
