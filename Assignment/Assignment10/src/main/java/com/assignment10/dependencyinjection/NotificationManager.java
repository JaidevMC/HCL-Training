package com.assignment10.dependencyinjection;

public class NotificationManager {

    private final NotificationService notificationService;

    // Constructor Injection
    public NotificationManager(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void notifyUser(String message) {

        notificationService.sendNotification(message);
    }
}