package com.example.userapi.controller;

import com.example.userapi.dto.UserDto;
import com.example.userapi.response.ApiResponse;
import com.example.userapi.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * REST Controller
 */
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * GET all users
     */
    @GetMapping
    public ApiResponse<List<UserDto>> getAllUsers(HttpServletRequest request) {

        return ApiResponse.<List<UserDto>>builder()
                .success(true)
                .message("Users retrieved successfully")
                .status(HttpStatus.OK.value())
                .data(userService.getAllUsers())
                .timestamp(LocalDateTime.now())
                .traceId(UUID.randomUUID().toString())
                .path(request.getRequestURI())
                .build();
    }

    /**
     * GET user by ID
     */
    @GetMapping("/{id}")
    public ApiResponse<UserDto> getUserById(
            @PathVariable Long id,
            HttpServletRequest request
    ) {

        UserDto user = userService.getUserById(id);

        return ApiResponse.<UserDto>builder()
                .success(true)
                .message("User retrieved successfully")
                .status(HttpStatus.OK.value())
                .data(user)
                .timestamp(LocalDateTime.now())
                .traceId(UUID.randomUUID().toString())
                .path(request.getRequestURI())
                .build();
    }
}

