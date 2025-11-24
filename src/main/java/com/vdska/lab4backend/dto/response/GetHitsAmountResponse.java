package com.vdska.lab4backend.dto.response;

import lombok.Value;

/**
 * DTO для ответа от сервиса получения количества всех точек пользователя.
 */
@Value
public class GetHitsAmountResponse {
    int code;
    long amount;
}
