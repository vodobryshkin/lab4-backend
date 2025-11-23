package com.vdska.lab4backend.dto.request;


import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO для передачи данных в веб-ресурс AuthResource (ресурс для аутентификации).
 * Описан в OpenAPI спецификации.
 */
@Data
@NoArgsConstructor
public class AuthRequest {
    private String username;
    private String password;
}
