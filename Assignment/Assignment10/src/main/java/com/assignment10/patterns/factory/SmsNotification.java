package com.assignment10.patterns.factory;

import com.assignment10.dependencyinjection.NotificationService;

public class SmsNotification implements NotificationService {

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS notification: " + message);
    }
}