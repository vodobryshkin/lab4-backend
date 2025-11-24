package com.vdska.lab4backend.service.hits;

import com.vdska.lab4backend.aop.logging.LoggedClass;
import com.vdska.lab4backend.dto.request.AddPointRequest;
import com.vdska.lab4backend.dto.response.AddPointResponse;
import com.vdska.lab4backend.dto.response.ValidationError;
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
 * Сервис для валидации поступивших координат и радиуса.
 */
@Stateless
@Named("hitsValidationService")
@LoggedClass
public class HitsValidationService {
    @Inject
    private Validator validator;

    /**
     * Метод, который проверят поступивший DTO с логином и паролем.
     *
     * @return null, если ошибок не обнаружено или DTO со списком найденных ошибок.
     */
    public Optional<AddPointResponse> validate(AddPointRequest addPointRequest) {
        Set<ConstraintViolation<AddPointRequest>> violations = validator.validate(addPointRequest);
        List<ValidationError> errors = new ArrayList<>();

        for (ConstraintViolation<AddPointRequest> v : violations) {
            String field = v.getPropertyPath().toString();
            String code = v.getConstraintDescriptor()
                    .getAnnotation()
                    .annotationType()
                    .getSimpleName();

            String message = v.getMessage();

            if (addPointRequest.isFull() || field.equals("r")) {
                errors.add(new ValidationError(field, code, message));
            }
        }

        if (errors.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(new AddPointResponse(422, "VALIDATION_ERROR", null, errors));
    }
}
