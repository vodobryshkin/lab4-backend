package com.vdska.lab4backend.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO для передачи данных в веб-ресурс AuthResource (ресурс для аутентификации).
 * Описан в OpenAPI спецификации.
 */
@Data
@NoArgsConstructor
public class AuthRequest {
    @NotBlank(message = "USERNAME_MUST_NOT_BE_EMPTY")
    @Size(min = 6, max = 30, message = "USERNAME_MUST_BE_BETWEEN_6_AND_30_SYMBOLS")
    @Pattern(
            regexp = "^[A-Za-z0-9-]+$",
            message = "USERNAME_CAN_ONLY_CONTAIN_LATIN_LETTERS_AND_NUMBERS"
    )
    private String username;

    @NotBlank(message = "PASSWORD_MUST_NOT_BE_EMPTY")
    @Pattern(
            regexp = "^[\\x21-\\x7E]{8,20}$",
            message = "PASSWORD_MUST_BE_8_TO_20_CHARACTERS_AND_CONTAIN_ONLY_ASCII_SYMBOLS"
    )
    private String password;
}
