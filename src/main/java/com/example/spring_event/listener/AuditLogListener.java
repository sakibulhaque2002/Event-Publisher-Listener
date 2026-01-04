package com.example.spring_event.listener;

import com.example.spring_event.event.UserRegisteredEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class AuditLogListener {

    @EventListener
    public void handle(UserRegisteredEvent event) {
        System.out.println("📝 Audit log created for user " + event.getUserId());
    }
}
