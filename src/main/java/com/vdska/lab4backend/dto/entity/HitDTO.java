package com.vdska.lab4backend.dto.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Value
@AllArgsConstructor
public class HitDTO {
    BigDecimal x;
    BigDecimal y;
    BigDecimal r;
    boolean status;

    @JsonFormat(
            shape = JsonFormat.Shape.STRING,
            pattern = "yyyy.MM.dd'T'HH:mm:ss"
    )
    @JsonProperty("date_of_creation")
    LocalDateTime dateTime;
}
