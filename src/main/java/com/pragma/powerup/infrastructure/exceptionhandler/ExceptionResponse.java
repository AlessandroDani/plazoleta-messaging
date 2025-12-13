package com.pragma.powerup.infrastructure.exceptionhandler;

import lombok.Getter;

@Getter
public enum ExceptionResponse {
    EMAIL_ALREADY_USED("Ya existe un usuario con ese correo electronico");

    private final String message;

    ExceptionResponse(String message) {
        this.message = message;
    }

}