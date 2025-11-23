package com.vdska.lab4backend.dto.response;

import lombok.Value;

/**
 * DTO для описания ошибки валидации во время проверки логина или пароля.
 */
@Value
public class AuthValidationError {
    String field;
    String code;
    String description;
}
