package com.example.spring_event.event;

import java.time.Instant;

public class UserRegisteredEvent {

    private final Long userId;
    private final String email;
    private final Instant registeredAt;

    public UserRegisteredEvent(Long userId, String email) {
        this.userId = userId;
        this.email = email;
        this.registeredAt = Instant.now();
    }

    public Long getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    public Instant getRegisteredAt() {
        return registeredAt;
    }
}
