package com.example.spring_event.listener;

import com.example.spring_event.event.UserRegisteredEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationStoreListener {

    @EventListener
    public void handle(UserRegisteredEvent event) {
        System.out.println("📥 Notification stored for user " + event.getUserId());
    }
}
