package com.example.spring_event.listener;

import com.example.spring_event.event.UserRegisteredEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class EventDebugListener {

    @EventListener
    public void handle(UserRegisteredEvent event) {
        System.out.println("🐞 Event received at " + event.getRegisteredAt());
    }
}
