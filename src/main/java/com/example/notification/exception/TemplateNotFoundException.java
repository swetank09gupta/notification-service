package com.example.notification.exception;

import java.util.UUID;

public class TemplateNotFoundException extends RuntimeException {
    public TemplateNotFoundException(UUID id) {
        super("Template not found: " + id);
    }
}
