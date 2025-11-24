package com.vdska.lab4backend.dto.security;

import lombok.Value;

/**
 * DTO, который возвращается от сервиса для работы с JWT-токенами в случае неудачной проверки.
 */
@Value
public class JwtTokenResponse {
    int code;
    boolean status;
    String message;
}
