
package com.hcl.notificationlab.notification;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

public class EmailNotification implements NotificationSender {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}
