package com.example.spring_event.listener;

import com.example.spring_event.event.UserRegisteredEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class AnalyticsListener {

    @Async
    @EventListener
    public void handle(UserRegisteredEvent event) {
        System.out.println("📊 Analytics updated for user " + event.getUserId());
    }
}
