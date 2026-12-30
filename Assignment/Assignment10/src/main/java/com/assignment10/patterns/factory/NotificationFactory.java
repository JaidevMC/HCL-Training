package com.assignment10.patterns.factory;

import com.assignment10.dependencyinjection.EmailNotification;
import com.assignment10.dependencyinjection.NotificationService;

public class NotificationFactory {

    public static NotificationService createNotification(String type) {

        if (type.equalsIgnoreCase("email")) {
            return new EmailNotification();
        }

        if (type.equalsIgnoreCase("sms")) {
            return new SmsNotification();
        }

        throw new IllegalArgumentException(
                "Unknown notification type: " + type
        );
    }
}