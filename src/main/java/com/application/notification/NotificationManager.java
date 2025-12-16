package com.application.notification;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationManager {
    private final NotificationService service;

    public NotificationManager(@Qualifier("sms") NotificationService service){
        this.service = service;
    }

    public void sendNotification(String message){
        service.send(message);
    }
}
