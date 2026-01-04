package com.example.spring_event.service;

import com.example.spring_event.dto.UserRegistrationRequest;
import com.example.spring_event.dto.UserRegistrationResponse;

public interface UserService {
    UserRegistrationResponse registerUser(UserRegistrationRequest request);
}
