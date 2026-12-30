package com.assignment10.patterns.adapter;

import com.assignment10.dependencyinjection.NotificationService;

public class SmsNotificationAdapter implements NotificationService {

    private final LegacySmsGateway gateway;

    public SmsNotificationAdapter(LegacySmsGateway gateway) {
        this.gateway = gateway;
    }

    @Override
    public void sendNotification(String message) {
        gateway.sendSms(message);
    }
}