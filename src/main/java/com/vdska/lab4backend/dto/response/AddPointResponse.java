package com.vdska.lab4backend.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.vdska.lab4backend.entity.Hit;
import lombok.Value;

import java.util.List;

/**
 * DTO для описания полученных данных от веб-ресурса HitsResource (ресурс для проверки попадания точек на координатную плоскость).
 * Описан в OpenAPI спецификации.
 */
@Value
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class AddPointResponse {
    int code;
    String message;
    Hit hit;

    @JsonProperty("validation_errors")
    List<ValidationError> validationErrors;
}
