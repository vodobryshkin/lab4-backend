package com.vdska.lab4backend.service.hits;

import com.vdska.lab4backend.aop.logging.LoggedClass;
import com.vdska.lab4backend.dto.request.AddPointRequest;
import com.vdska.lab4backend.dto.response.AddPointResponse;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.ws.rs.core.Response;

import java.util.Optional;

/**
 * Сервис, в котором реализована логика работы с точками.
 */
@Stateless
@Named("hitsService")
@LoggedClass
public class HitsService {
    @Inject
    @Named("hitsValidationService")
    private HitsValidationService hitsValidationService;

    /**
     * @param addPointRequest DTO с данными для добавления точки.
     * @return результат добавления.
     */
    public AddPointResponse addPoint(AddPointRequest addPointRequest) {
        Optional<AddPointResponse> addPointResponse = hitsValidationService.validate(addPointRequest);

        return addPointResponse.orElseGet(() -> new AddPointResponse(200, true, "Все заебись: " + addPointRequest.toString(), null));

    }
}
