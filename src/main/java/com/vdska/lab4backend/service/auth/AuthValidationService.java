package com.vdska.lab4backend.service.auth;

import com.vdska.lab4backend.aop.interceptor.logging.LoggedClass;
import com.vdska.lab4backend.dto.request.AuthRequest;
import com.vdska.lab4backend.dto.response.AuthResponse;
import com.vdska.lab4backend.dto.response.AuthValidationError;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Сервис для валидации поступивших логина и пароля.
 */
@Stateless
@Named("authValidationService")
@LoggedClass
public class AuthValidationService {
    @Inject
    private Validator validator;

    /**
     * Метод, который проверят поступивший DTO с логином и паролем.
     *
     * @return null, если ошибок не обнаружено или DTO со списком найденных ошибок.
     */
    public Optional<AuthResponse> validate(AuthRequest authRequest) {
        Set<ConstraintViolation<AuthRequest>> violations = validator.validate(authRequest);
        List<AuthValidationError> errors = new ArrayList<>();

        for (ConstraintViolation<AuthRequest> v : violations) {
            String field = v.getPropertyPath().toString();
            String code = v.getConstraintDescriptor()
                    .getAnnotation()
                    .annotationType()
                    .getSimpleName();
            String message = v.getMessage();

            errors.add(new AuthValidationError(field, code, message));
        }

        if (errors.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(new AuthResponse(422, false, "VALIDATION_ERROR", errors));
    }
}
