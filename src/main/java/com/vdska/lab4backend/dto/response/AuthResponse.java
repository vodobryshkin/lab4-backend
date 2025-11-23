package com.vdska.lab4backend.dto.response;

import lombok.Value;

/**
 * DTO для описания полученных данных от веб-ресурс AuthResource (ресурс для аутентификации).
 * Описан в OpenAPI спецификации.
 */
@Value
public class AuthResponse {
    int code;
    boolean status;
    String message;
}