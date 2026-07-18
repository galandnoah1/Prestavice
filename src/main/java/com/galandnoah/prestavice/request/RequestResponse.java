package com.galandnoah.prestavice.request;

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
public class RequestResponse {
    private String description;
    private String title;
    private String service;
    private String city;
    private String address;
    private String toCall;
    private Boolean isActive;
    private UUID id;
    private UUID userId;
    private String username;
    private Timestamp createdAt;
}
