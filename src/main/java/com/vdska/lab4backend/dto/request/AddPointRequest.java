package com.vdska.lab4backend.dto.request;


import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO, который отправляется на сервис проверки на попадание точки на координатную плоскость.
 */
@Data
@NoArgsConstructor
public class AddPointRequest {
    @NotBlank
    @Pattern(
            regexp = "^-?\\d+(\\.\\d+)?$",
            message = "X_CAN_ONLY_CONTAIN_NUMBERS_POINT_AND_MINUS_IN_THE_BEGINNING"
    )
    @DecimalMin(value = "-3", inclusive = false, message = "X_SHOULD_BE_GREATER_THAN_-3")
    @DecimalMax(value = "5", inclusive = false, message = "X_SHOULD_BE_LOWER_THAN_5")
    private String x;

    @NotBlank
    @Pattern(
            regexp = "^-?\\d+(\\.\\d+)?$",
            message = "Y_CAN_ONLY_CONTAIN_NUMBERS_POINT_AND_MINUS_IN_THE_BEGINNING"
    )
    @DecimalMin(value = "-3", inclusive = false, message = "Y_SHOULD_BE_GREATER_THAN_-3")
    @DecimalMax(value = "5", inclusive = false, message = "Y_SHOULD_BE_LOWER_THAN_5")
    private String y;

    @NotBlank
    @Pattern(
            regexp = "^-?\\d+(\\.\\d+)?$",
            message = "R_CAN_ONLY_CONTAIN_NUMBERS_POINT_AND_MINUS_IN_THE_BEGINNING"
    )
    @DecimalMin(value = "-3", inclusive = false, message = "R_SHOULD_BE_GREATER_THAN_-3")
    @DecimalMax(value = "5", inclusive = false, message = "R_SHOULD_BE_LOWER_THAN_5")
    private String r;

    private boolean full;
}
