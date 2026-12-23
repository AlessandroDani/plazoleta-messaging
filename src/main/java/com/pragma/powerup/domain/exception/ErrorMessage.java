package com.pragma.powerup.domain.exception;

public enum ErrorMessage {
    INVALID_FIELDS("Uno o más campos no son válidos.");

    private final String template;

    ErrorMessage(String template) {
        this.template = template;
    }

    public String format(Object... args) {
        return String.format(template, args);
    }
}
