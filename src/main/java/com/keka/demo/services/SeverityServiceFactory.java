package com.keka.demo.services;

import com.keka.demo.interfaces.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SeverityServiceFactory {

    @Autowired
    private SevereNotificationService severeNotificationService;


    public NotificationService getSeverityService(String severity) {
        switch (severity.toUpperCase()) {
            case "CRITICAL":
                return severeNotificationService;
            case "MAJOR":
                // need to be replaced
                return severeNotificationService;
            case "MINOR":
                return severeNotificationService;
            default:
                throw new IllegalArgumentException("Unknown severity: " + severity);
        }
    }
}
