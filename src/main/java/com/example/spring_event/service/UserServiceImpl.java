package com.example.spring_event.service;

import com.example.spring_event.dto.UserRegistrationRequest;
import com.example.spring_event.dto.UserRegistrationResponse;
import com.example.spring_event.event.UserRegisteredEvent;
import com.example.spring_event.repository.UserRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ApplicationEventPublisher eventPublisher;

    public UserServiceImpl(UserRepository userRepository,
                           ApplicationEventPublisher eventPublisher) {
        this.userRepository = userRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public UserRegistrationResponse registerUser(UserRegistrationRequest request) {

        Long userId = userRepository.save(request.getName(), request.getEmail());

        UserRegisteredEvent event =
                new UserRegisteredEvent(userId, request.getEmail());

        eventPublisher.publishEvent(event);

        return new UserRegistrationResponse(userId, "User registered successfully");
    }
}
