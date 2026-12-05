package com.tasara.tasarabeauty.exception.error;

import java.time.LocalDateTime;
import java.util.UUID;
public class Error {

    private String message;
    private String code;
    private LocalDateTime timestamp;

    public Error(String message, LocalDateTime timestamp) {
        this.message = message;
        this.code = UUID.randomUUID().toString();
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getCode() {
        return code;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}