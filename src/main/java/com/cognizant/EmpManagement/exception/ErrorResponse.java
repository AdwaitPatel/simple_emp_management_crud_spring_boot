package com.cognizant.EmpManagement.exception;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class ErrorResponse {

    private boolean success;
    private String message;
    private int status;
    private LocalDateTime timestamp;

    public ErrorResponse(
            boolean success,
            String message,
            int status,
            LocalDateTime timestamp
    ) {
        this.success = success;
        this.message = message;
        this.status = status;
        this.timestamp = timestamp;
    }
}