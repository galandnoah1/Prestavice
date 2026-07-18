package com.galandnoah.prestavice.request;

import com.galandnoah.prestavice.common.Response;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/requests")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Requests", description = "Gestion des demandes de service (requests)")
public class RequestController {

    private final RequestService requestService;

    @PostMapping
    @Operation(summary = "Créer une nouvelle requête")
    @PreAuthorize("hasRole('ROLE_USER')")
    public ResponseEntity<Response<RequestResponse>> create(@RequestBody CreateRequest requestDTO) {
        log.info("POST /api/requests - création d'une requête pour userId={}", requestDTO.getUserId());

        RequestResponse data = requestService.create(requestDTO);

        Response<RequestResponse> response = Response.<RequestResponse>builder()
                .responseCode(HttpStatus.CREATED.value())
                .responseMessage("Requête créée avec succès")
                .data(data)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une requête par son id")
    public ResponseEntity<Response<RequestResponse>> getById(@PathVariable UUID id) {
        log.info("GET /api/requests/{} - récupération par id", id);

        RequestResponse data = requestService.getRequestById(id);

        Response<RequestResponse> response = Response.<RequestResponse>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Requête récupérée avec succès")
                .data(data)
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/city")
    @PreAuthorize("hasRole('ROLE_ARTISAN)")
    @Operation(summary = "Récupérer les requêtes par ville")
    public ResponseEntity<Response<List<RequestResponse>>> getByCity(@RequestParam String city) {
        log.info("GET /api/requests/city/{} - récupération par ville", city);

        List<RequestResponse> data = requestService.getRequestByCity(city);

        Response<List<RequestResponse>> response = Response.<List<RequestResponse>>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Requêtes récupérées avec succès")
                .data(data)
                .totalData((long) data.size())
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/service")
    @PreAuthorize("hasRole('ROLE_ARTISAN')")
    @Operation(summary = "Récupérer les requêtes par service")
    public ResponseEntity<Response<List<RequestResponse>>> getByService(@RequestParam String service) {
        log.info("GET /api/requests/service/{} - récupération par service", service);

        List<RequestResponse> data = requestService.getRequestByService(service);

        Response<List<RequestResponse>> response = Response.<List<RequestResponse>>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Requêtes récupérées avec succès")
                .data(data)
                .totalData((long) data.size())
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    @Operation(summary = "Récupérer les requêtes par ville et service")
    @PreAuthorize("hasRole('ROLE_ARTISAN')")
    public ResponseEntity<Response<List<RequestResponse>>> getByCityAndService(
            @RequestParam String city,
            @RequestParam String service) {
        log.info("GET /api/requests/search?city={}&service={} - récupération par ville et service", city, service);

        List<RequestResponse> data = requestService.getRequestByCityAndService(city, service);

        Response<List<RequestResponse>> response = Response.<List<RequestResponse>>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Requêtes récupérées avec succès")
                .data(data)
                .totalData((long) data.size())
                .build();

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une requête existante")
    public ResponseEntity<Response<RequestResponse>> update(
            @PathVariable UUID id,
            @RequestBody CreateRequest requestDTO) {
        log.info("PUT /api/requests/{} - mise à jour", id);

        RequestResponse data = requestService.update(id, requestDTO);

        Response<RequestResponse> response = Response.<RequestResponse>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Requête mise à jour avec succès")
                .data(data)
                .build();

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une requête")
    @PreAuthorize("hasRole('ROLE_ARTISAN')")
    public ResponseEntity<Response<Void>> delete(@PathVariable UUID id) {
        log.info("DELETE /api/requests/{} - suppression", id);

        requestService.delete(id);

        Response<Void> response = Response.<Void>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Requête supprimée avec succès")
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Récupérer toutes les requêtes")
    public ResponseEntity<Response<List<RequestResponse>>> getAllRequest() {
        log.info("GET /api/requests - récupération de toutes les requêtes");

        List<RequestResponse> data = requestService.getAllRequest();

        Response<List<RequestResponse>> response = Response.<List<RequestResponse>>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Requêtes récupérées avec succès")
                .data(data)
                .totalData((long) data.size())
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Récupérer les requêtes d'un utilisateur")
    public ResponseEntity<Response<List<RequestResponse>>> getRequestPerUser(@PathVariable UUID userId) {
        log.info("GET /api/requests/user/{} - récupération des requêtes de l'utilisateur", userId);

        List<RequestResponse> data = requestService.getRequestPerUser(userId);

        Response<List<RequestResponse>> response = Response.<List<RequestResponse>>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Requêtes récupérées avec succès")
                .data(data)
                .totalData((long) data.size())
                .build();

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/complete")
    @Operation(summary = "Marquer une requête comme terminée")
    public ResponseEntity<Response<RequestResponse>> markAsCompleted(@PathVariable UUID id) {
        log.info("PATCH /api/v1/requests/{}/complete - marquage comme terminée", id);

        RequestResponse data = requestService.markAsCompleted(id);

        Response<RequestResponse> response = Response.<RequestResponse>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Requête marquée comme terminée")
                .data(data)
                .build();

        return ResponseEntity.ok(response);
    }
}