package com.galandnoah.prestavice.request;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateRequest {
    private UUID userId;
    private String title;
    private String description;
    private String service;
    private String city;
    private String address;
    private String toCall;
}
