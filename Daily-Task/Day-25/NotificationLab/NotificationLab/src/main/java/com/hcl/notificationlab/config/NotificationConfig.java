
package com.hcl.notificationlab.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.hcl.notificationlab.notification.EmailNotification;

@Configuration
public class NotificationConfig {

    @Bean
    public EmailNotification emailNotification() {
        return new EmailNotification();
    }
}
