package com.tasara.tasarabeauty.exception;

import com.tasara.tasarabeauty.exception.error.IntegrityError;
import org.springframework.http.HttpStatus;
import java.time.LocalDateTime;

public class EntityIntegrityException extends RuntimeException {

    private final HttpStatus status;
    private final String requestId;
    private final LocalDateTime timestamp;

    public EntityIntegrityException(HttpStatus status, String message, String requestId) {
        super(message);
        this.status = status;
        this.requestId = requestId;
        this.timestamp = LocalDateTime.now();
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getRequestId() {
        return requestId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public IntegrityError getIntegrityError() {
        return new IntegrityError(
                super.getMessage(),
                this.requestId,
                this.timestamp
        );
    }
}
