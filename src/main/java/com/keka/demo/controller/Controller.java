package com.keka.demo.controller;

import com.keka.demo.dto.IncidentRequest;
import com.keka.demo.NotificationResponse;
import com.keka.demo.interfaces.IncidentService;
import com.keka.demo.models.Incident;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("v1/api/")
public class Controller {

    @Autowired
    private IncidentService incidentService;


    @PostMapping("/incidents")
    public Incident createIncident(@RequestBody IncidentRequest incidentRequest) {
        return incidentService.createIncident(incidentRequest);
    }

    @GetMapping("/incidents")
    public List<NotificationResponse> getIncidents(@RequestParam String status) {
        return incidentService.getAllIncidents(status);
    }

}
