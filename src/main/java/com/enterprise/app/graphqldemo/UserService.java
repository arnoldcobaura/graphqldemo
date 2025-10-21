package com.enterprise.app.graphqldemo;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    private final List<User> users = List.of(
        new User(1L, "Tony Stark", "tony@starkindustries.com"),
        new User(2L, "Steve Rogers", "steve@avengers.com")
    );

    public List<User> getAll() {
        return users;
    }

    public User getById(Long id) {
        return users.stream().filter(u -> u.getId().equals(id)).findFirst().orElse(null);
    }
}
