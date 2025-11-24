package com.vdska.lab4backend.dto.request;

import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.QueryParam;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO для отправки query string в метод получения точек.
 */
@Data
@NoArgsConstructor
public class GetHitsPageRequest {
    @QueryParam("limit")
    @DefaultValue("20")
    private long limit;

    @QueryParam("offset")
    @DefaultValue("0")
    private int offset;
}
