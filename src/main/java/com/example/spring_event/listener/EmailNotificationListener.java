package com.example.spring_event.listener;

import com.example.spring_event.event.UserRegisteredEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationListener {

    @Async
    @EventListener
    public void handle(UserRegisteredEvent event) {
        System.out.println("📧 Sending welcome email to " + event.getEmail());
    }
}
