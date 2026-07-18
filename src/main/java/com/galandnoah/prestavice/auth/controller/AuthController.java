package com.galandnoah.prestavice.auth.controller;

import com.galandnoah.prestavice.auth.dto.*;
import com.galandnoah.prestavice.auth.service.AuthService;
import com.galandnoah.prestavice.common.Response;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(path = "/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Auth API")
@Slf4j
public class AuthController {
    private final AuthService authService;
    // REGISTER
    @Operation(summary = "Inscription")
    @PostMapping(path = "/register")
    public ResponseEntity<Object> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    // LOGIN
    @Operation(summary = "Login")
    @PostMapping("/login")
    public ResponseEntity<Object> login(@Valid @RequestBody LoginRequest request) {
        log.info("POST /api/v1/auth/login");
        return ResponseEntity.ok(authService.login(request));
    }


    @Operation(summary = "Get logged user")
    @GetMapping("/user")
    @PreAuthorize("hasRole('ROLE_USER')")
    public ResponseEntity<Object> getUser() {
        return ResponseEntity.ok(authService.getUser());
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les utilisateurs")
    public ResponseEntity<Response<List<UserResponse>>> getAllUsers() {
        log.info("GET /api/v1/users - récupération de tous les utilisateurs");
        return ResponseEntity.ok(authService.getAllUsers());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un utilisateur par id")
    public ResponseEntity<Response<UserResponse>> getById(@PathVariable UUID id) {
        log.info("GET /api/v1/users/{} - récupération par id", id);
        return ResponseEntity.ok(authService.getUserById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour le profil d'un utilisateur")
    public ResponseEntity<Response<UserResponse>> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateUserRequest request) {
        log.info("PUT /api/v1/users/{} - mise à jour du profil", id);
        return ResponseEntity.ok(authService.update(id, request));
    }

    @PatchMapping("/{id}/password")
    @Operation(summary = "Changer le mot de passe d'un utilisateur")
    public ResponseEntity<Response<Void>> changePassword(
            @PathVariable UUID id,
            @Valid @RequestBody ChangePasswordRequest request) {
        log.info("PATCH /api/v1/users/{}/password - changement de mot de passe", id);
        authService.changePassword(id, request);
        return ResponseEntity.ok(Response.<Void>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Mot de passe modifié avec succès")
                .build());
    }

    @PatchMapping("/{id}/deactivate")
    @Operation(summary = "Désactiver un compte utilisateur")
    public ResponseEntity<Response<Void>> deactivate(@PathVariable UUID id) {
        log.info("PATCH /api/v1/users/{}/deactivate - désactivation", id);
        authService.deactivate(id);
        return ResponseEntity.ok(Response.<Void>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Compte désactivé avec succès")
                .build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer définitivement un utilisateur")
    public ResponseEntity<Response<Void>> delete(@PathVariable UUID id) {
        log.info("DELETE /api/v1/users/{} - suppression", id);
        authService.delete(id);
        return ResponseEntity.ok(Response.<Void>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("Utilisateur supprimé avec succès")
                .build());
    }
}
