package com.vdska.lab4backend.dto.response;

import lombok.Value;

/**
 * DTO для описания ошибки валидации во время проверки логина или пароля.
 * Описан в OpenAPI спецификации.
 */
@Value
public class ValidationError {
    String field;
    String code;
    String description;
}
