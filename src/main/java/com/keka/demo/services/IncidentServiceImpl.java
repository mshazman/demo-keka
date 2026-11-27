package com.keka.demo.services;

import com.keka.demo.models.Incident;
import com.keka.demo.dto.IncidentRequest;
import com.keka.demo.dto.IncidentStatus;
import com.keka.demo.NotificationRepository;
import com.keka.demo.NotificationResponse;
import com.keka.demo.models.Notifications;
import com.keka.demo.interfaces.NotificationService;
import com.keka.demo.interfaces.IncidentService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class IncidentServiceImpl implements IncidentService {

    private NotificationRepository notificationRepository;
    private SeverityServiceFactory severityServiceFactory;
    public IncidentServiceImpl(SeverityServiceFactory severityServiceFactory) {
        this.notificationRepository = new NotificationRepository();
        this.severityServiceFactory = severityServiceFactory;
    }

    @Override
    public Incident createIncident(IncidentRequest incidenRequest) {
        Incident incident = Incident.builder()
                .id(java.util.UUID.randomUUID())
                .serviceId(incidenRequest.getServiceId())
                .severity(incidenRequest.getSeverity())
                .title(incidenRequest.getTitle())
                .description(incidenRequest.getDescription())
                .dedupKey(incidenRequest.getDedupKey())
                .timestamp(incidenRequest.getTimestamp())
                .status(IncidentStatus.OPEN)
                .build();
        notificationRepository.saveIncident(incident);
        NotificationService actionService = severityServiceFactory.getSeverityService(incident.getSeverity());
        actionService.takeAction(incident);
        return incident;
    }

    @Override
    public List<NotificationResponse> getAllIncidents(String status) {
        //Need pagination and filtering logic here, for now returning empty list

        List<Incident> incidents = notificationRepository.getAllIncidents(status);

        List<NotificationResponse> notificationResponses = new ArrayList<>() ;

        incidents.stream().map(incident -> {
            // not ideal to query in loop - need to change
            List<Notifications> notifications = notificationRepository.getNotificationByIncidentId(incident.getId().toString());

        NotificationResponse notificationResponse = NotificationResponse.builder()
                    .id(incident.getId())
                    .serviceId(incident.getServiceId())
                    .severity(incident.getSeverity())
                    .title(incident.getTitle())
                    .description(incident.getDescription())
                    .dedupKey(incident.getDedupKey())
                    .timestamp(incident.getTimestamp())
                    .notifications(notifications)
                    .build();
            notificationResponses.add(notificationResponse);
            return notificationResponse;
        }).toList();
        return notificationResponses;
    }
}
