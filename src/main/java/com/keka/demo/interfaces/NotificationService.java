package com.keka.demo.interfaces;

import com.keka.demo.models.Incident;

public interface NotificationService {

    void takeAction(Incident incident);
}
