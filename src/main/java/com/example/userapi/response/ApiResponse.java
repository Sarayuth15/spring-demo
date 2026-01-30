package com.example.userapi.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Generic API response wrapper
 * This keeps all APIs consistent
 */

@Data
@Builder
public class ApiResponse<T> {
    private boolean success;
    private String message;
    private int status;
    private T data;
    private LocalDateTime timestamp;
    private String traceId;
    private String path;
}
