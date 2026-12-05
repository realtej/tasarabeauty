package com.tasara.tasarabeauty.exception.error;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class IntegrityError {

    private String message;
    private String requestId;
    private LocalDateTime timestamp;
    private String code;

    public IntegrityError(String message, String requestId, LocalDateTime timestamp, String code) {
        this.message = message;
        this.requestId = UUID.randomUUID().toString();
        this.timestamp = timestamp;
        this.code = code;

    }

    public IntegrityError(String message, String requestId, LocalDateTime timestamp) {

    }
}
