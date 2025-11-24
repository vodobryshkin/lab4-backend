package com.vdska.lab4backend.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.vdska.lab4backend.entity.Hit;
import lombok.Value;

import java.util.List;

/**
 * DTO для описания полученных данных при запросе точек.
 * Описан в OpenAPI спецификации.
 */
@Value
public class GetHitsPageResponse {
    int code;

    List<Hit> hits;
}
