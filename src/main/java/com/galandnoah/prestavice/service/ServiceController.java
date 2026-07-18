package com.galandnoah.prestavice.service;

import com.galandnoah.prestavice.common.Response;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/services")
@Slf4j
@Tag(name = "Services", description = "Liste des services les plus demandés au Cameroun")
public class ServiceController {

    private static final List<String> SERVICES = List.of(
            "Plomberie",
            "Électricité",
            "Menuiserie",
            "Peinture",
            "Maçonnerie",
            "Climatisation",
            "Coiffure",
            "Ménage à domicile",
            "Informatique/Electronique",
            "Certification et legalisation"
    );

    @GetMapping
    @Operation(summary = "Récupérer la liste des services disponibles")
    public ResponseEntity<Response<List<String>>> getAllServices() {
        log.info("GET /api/v1/services - récupération des services");

        Response<List<String>> response = Response.<List<String>>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Services récupérés avec succès")
                .data(SERVICES)
                .totalData((long) SERVICES.size())
                .build();

        return ResponseEntity.ok(response);
    }
}