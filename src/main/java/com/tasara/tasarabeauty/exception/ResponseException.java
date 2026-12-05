package com.tasara.tasarabeauty.exception;

import com.tasara.tasarabeauty.exception.error.Error;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public class ResponseException extends RuntimeException {

    private HttpStatus status;

    public ResponseException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }


    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    public Error getError() {
        return new Error(
                getMessage(),
                LocalDateTime.now()
        );
    }

    public void getmessage(Error error) {}
}