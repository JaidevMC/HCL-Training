
package com.hcl.notificationlab.notification;

import org.springframework.stereotype.Component;

@Component("smsNotification")
public class SMSNotification implements NotificationSender {

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}
