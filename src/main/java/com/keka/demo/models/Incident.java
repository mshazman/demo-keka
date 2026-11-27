package com.keka.demo.models;

import com.keka.demo.dto.IncidentStatus;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class Incident {
    private UUID id;
    private String serviceId;
    private String severity;
    private String title;
    private String description;
    private String dedupKey;
    private String timestamp;
    private IncidentStatus status;
}
