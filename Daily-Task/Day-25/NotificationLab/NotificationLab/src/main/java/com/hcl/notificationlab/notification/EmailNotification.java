
package com.hcl.notificationlab.notification;


public class EmailNotification implements NotificationSender {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}
