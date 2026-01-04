package com.example.spring_event.listener;

import com.example.spring_event.event.UserRegisteredEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class UserProfileListener {

    @EventListener
    public void handle(UserRegisteredEvent event) {
        System.out.println("👤 User profile created for user " + event.getUserId());
    }
}
