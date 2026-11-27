package com.keka.demo.models;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class Notifications {
    private UUID id;
    private String incidentId;
    private String message;
    private String status;
}


