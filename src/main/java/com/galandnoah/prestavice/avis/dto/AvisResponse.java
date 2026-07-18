package com.galandnoah.prestavice.avis.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AvisResponse {
    private UUID id;
    private Integer rating;
    private String comment;
    private UUID artisanId;
    private String artisanFirstname;
    private String artisanLastname;
    private String artisanService;
    private UUID userId;
    private String username;
    private Timestamp createdAt;
}