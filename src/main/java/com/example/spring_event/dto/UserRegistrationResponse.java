package com.example.spring_event.dto;

public class UserRegistrationResponse {

    private Long userId;
    private String message;

    public UserRegistrationResponse(Long userId, String message) {
        this.userId = userId;
        this.message = message;
    }

    public Long getUserId() {
        return userId;
    }

    public String getMessage() {
        return message;
    }
}
