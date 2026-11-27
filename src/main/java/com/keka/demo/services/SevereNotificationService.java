package com.keka.demo.services;

import com.keka.demo.models.Incident;
import com.keka.demo.NotificationRepository;
import com.keka.demo.models.Notifications;
import com.keka.demo.interfaces.NotificationService;
import org.springframework.stereotype.Service;

@Service
public class SevereNotificationService implements NotificationService {

    private NotificationRepository notificationRepository;

    public SevereNotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public void takeAction(Incident incident) {
        // Implement the logic to take action on the incident
        Notifications notification = Notifications.builder()
                .id(java.util.UUID.randomUUID())
                .incidentId(incident.getId().toString())
                .message("Severe incident detected")
                .build();
        notificationRepository.saveNotifications(incident.getId().toString(), notification);

        // call the API
        System.out.println("Calling the user: " + incident.getId());
    }
}

