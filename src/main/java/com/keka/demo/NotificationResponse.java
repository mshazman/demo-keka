package com.keka.demo;

import com.keka.demo.models.Notifications;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@Builder
public class NotificationResponse {
    private UUID id;
    private String serviceId;
    private String severity;
    private String title;
    private String description;
    private String dedupKey;
    private String timestamp;
    private List<Notifications> notifications;
}
