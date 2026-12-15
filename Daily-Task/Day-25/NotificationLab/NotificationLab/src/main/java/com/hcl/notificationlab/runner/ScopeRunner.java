
package com.hcl.notificationlab.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import com.hcl.notificationlab.notification.EmailNotification;
import com.hcl.notificationlab.service.StudentService;

import com.hcl.notificationlab.scope.ScopeTracker;
import com.hcl.notificationlab.scope.PrototypeTracker;

@Component
public class ScopeRunner implements CommandLineRunner {

    private final ApplicationContext context;
    private final StudentService studentService;

    public ScopeRunner(ApplicationContext context, StudentService studentService) {
        this.context = context;
        this.studentService = studentService;
    }

    @Override
    public void run(String... args) {

        System.out.println("----- SINGLETON SCOPE -----");

        ScopeTracker obj1 = context.getBean(ScopeTracker.class);
        ScopeTracker obj2 = context.getBean(ScopeTracker.class);

        System.out.println("Object 1: " + System.identityHashCode(obj1));
        System.out.println("Object 2: " + System.identityHashCode(obj2));
        System.out.println("Are both objects same? " + (obj1 == obj2));


        System.out.println("----- PROTOTYPE SCOPE -----");

        PrototypeTracker obj3 = context.getBean(PrototypeTracker.class);
        PrototypeTracker obj4 = context.getBean(PrototypeTracker.class);

        System.out.println("Object 3: " + System.identityHashCode(obj3));
        System.out.println("Object 4: " + System.identityHashCode(obj4));
        System.out.println("Are both objects same? " + (obj3 == obj4));

        System.out.println("----- CONFIGURATION BEAN -----");

        EmailNotification email =
                context.getBean(EmailNotification.class);

        email.sendNotification("Welcome using @Bean!");

        System.out.println("----- REPOSITORY TEST -----");

        studentService.registerStudent();
    }
}
