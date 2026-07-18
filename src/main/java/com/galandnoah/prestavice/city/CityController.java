package com.galandnoah.prestavice.city;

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
@RequestMapping("/api/v1/cities")
@Slf4j
@Tag(name = "Cities", description = "Liste des villes disponibles au Cameroun")
public class CityController {

    private static final List<String> CITIES = List.of(
            "Douala",
            "Yaoundé",
            "Bafoussam",
            "Bamenda",
            "Garoua",
            "Maroua",
            "Ngaoundéré",
            "Bertoua",
            "Ebolowa",
            "Kribi"
    );

    @GetMapping
    @Operation(summary = "Récupérer la liste des villes disponibles")
    public ResponseEntity<Response<List<String>>> getAllCities() {
        log.info("GET /api/v1/cities - récupération des villes");

        Response<List<String>> response = Response.<List<String>>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Villes récupérées avec succès")
                .data(CITIES)
                .totalData((long) CITIES.size())
                .build();

        return ResponseEntity.ok(response);
    }
}