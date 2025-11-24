package com.vdska.lab4backend.service.hits;

import com.vdska.lab4backend.aop.logging.LoggedClass;
import com.vdska.lab4backend.dto.request.AddPointRequest;
import com.vdska.lab4backend.dto.response.AddPointResponse;
import com.vdska.lab4backend.repository.hits.HitsRepository;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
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

    @Inject
    @Named("checkoutService")
    private CheckoutService checkoutService;

    @Inject
    @Named("hitsRepository")
    private HitsRepository hitsRepository;

    @PostConstruct
    public void init() {
        ClassLoader cl = Thread.currentThread().getContextClassLoader();
        try (InputStream areas = cl.getResourceAsStream("areas.json")) {
            Path a = Files.createTempFile("areas", ".json");
            assert areas != null;
            Files.copy(areas, a, StandardCopyOption.REPLACE_EXISTING);

            checkoutService.setAreasRequest(a.toString());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * @param addPointRequest DTO с данными для добавления точки.
     * @return результат добавления.
     */
    public AddPointResponse addPoint(String username, AddPointRequest addPointRequest) {
        Optional<AddPointResponse> addPointResponseOptional = hitsValidationService.validate(addPointRequest);

        if (addPointResponseOptional.isPresent()) {
            return addPointResponseOptional.get();
        }

        AddPointResponse addPointResponse = checkoutService.checkRequest(addPointRequest);

        hitsRepository.addHitToUserWithUsername(username, addPointResponse.getHit());

        return addPointResponse;
    }
}