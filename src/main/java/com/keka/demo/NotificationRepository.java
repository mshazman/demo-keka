package com.keka.demo;

import com.keka.demo.models.Incident;
import com.keka.demo.models.Notifications;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;

@Component
public class NotificationRepository {

    private HashMap<String, Incident> incidentMap;

    private HashMap<String, List<Notifications>> notificationMap;

    public NotificationRepository() {
        this.incidentMap = new HashMap<>();
        this.notificationMap = new HashMap<>();
    }


    public void saveIncident(Incident incident) {
        incidentMap.put(incident.getId().toString(), incident);
    }

    public List<Incident> getAllIncidents(String status) {
        return incidentMap.values().stream()
                .filter(incident -> status.equals(incident.getStatus().toString()))
                .toList();
    }

    public List<Notifications> getNotificationByIncidentId(String incidentId) {
        return notificationMap.getOrDefault(incidentId, List.of());
    }

    public void saveNotifications(String incidentId, Notifications notification) {
        // one notification for now - Append only if there are multiple notifications for the same incident
        notificationMap.put(incidentId, List.of(notification));
    }
}
