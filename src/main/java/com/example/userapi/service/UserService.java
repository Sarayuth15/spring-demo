package com.example.userapi.service;

import com.example.userapi.dto.UserDto;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer
 * Business logic lives here
 */
@Service
public class UserService {

    // Static data
    private final List<UserDto> users = List.of(
            new UserDto(101L, "piseth", "piseth@javaschool.com"),
            new UserDto(102L, "sokha", "sokha@javaschool.com")
    );

    /**
     * Get all users
     * */
    public List<UserDto> getAllUsers() {
        return users;
    }

    /**
     * Find user by ID
     */
    public UserDto getUserById(Long id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
