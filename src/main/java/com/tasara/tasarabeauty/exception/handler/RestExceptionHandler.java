package com.tasara.tasarabeauty.exception.handler;

import org.springframework.http.HttpStatus;

public class RestExceptionHandler {

    HttpStatus status;
    String message;

    public RestExceptionHandler(HttpStatus status, String message) {
        this.status = status;
        this.message = message;
    }
}
