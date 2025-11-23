package com.vdska.lab4backend.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.util.List;

/**
 * DTO для описания полученных данных от веб-ресурс AuthResource (ресурс для аутентификации).
 * Описан в OpenAPI спецификации.
 */
@Value
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class AuthResponse {
    int code;
    boolean status;
    String message;

    @JsonProperty("validation_errors")
    List<AuthValidationError> validationErrors;
}