
package com.hcl.notificationlab.service;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Qualifier;
import com.hcl.notificationlab.notification.NotificationSender;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationSender notificationSender;

    public NotificationService(@Qualifier("smsNotification") NotificationSender notificationSender) {
        this.notificationSender = notificationSender;
    }

    @PostConstruct
    public void init() {
        System.out.println("NotificationService bean has been initialized!");
    }

    public void notifyUser(String message) {
        notificationSender.sendNotification(message);
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("NotificationService bean is being destroyed!");
    }
}
