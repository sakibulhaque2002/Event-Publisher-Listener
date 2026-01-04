package com.example.spring_event.repository;

import org.springframework.stereotype.Repository;

import java.util.concurrent.atomic.AtomicLong;

@Repository
public class UserRepository {

    private final AtomicLong idGenerator = new AtomicLong(1);

    public Long save(String name, String email) {
        return idGenerator.getAndIncrement();
    }
}
