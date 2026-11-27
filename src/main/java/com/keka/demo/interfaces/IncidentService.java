package com.keka.demo.interfaces;

import com.keka.demo.models.Incident;
import com.keka.demo.dto.IncidentRequest;
import com.keka.demo.NotificationResponse;

import java.util.List;

public interface IncidentService {

    Incident createIncident(IncidentRequest incidenRequest);

    List<NotificationResponse> getAllIncidents(String status);
}
