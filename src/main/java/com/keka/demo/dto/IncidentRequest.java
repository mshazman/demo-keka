package com.keka.demo.dto;

import lombok.Data;

@Data
public class IncidentRequest {

    // Need to add validation for these fields
    private String serviceId;
    private String severity;
    private String title;
    private String description;
    private String dedupKey;
    private String timestamp;
}
