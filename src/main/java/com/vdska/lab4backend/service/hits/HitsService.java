package com.vdska.lab4backend.service.hits;

import com.vdska.lab4backend.aop.logging.LoggedClass;
import com.vdska.lab4backend.dto.entity.HitDTO;
import com.vdska.lab4backend.dto.request.AddPointRequest;
import com.vdska.lab4backend.dto.request.GetHitsPageRequest;
import com.vdska.lab4backend.dto.response.AddPointResponse;
import com.vdska.lab4backend.dto.response.GetHitsAmountResponse;
import com.vdska.lab4backend.dto.response.GetHitsPageResponse;
import com.vdska.lab4backend.entity.Hit;
import com.vdska.lab4backend.mapper.HitMapper;
import com.vdska.lab4backend.repository.hits.HitsRepository;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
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

    @Inject
    @Named("hitMapper")
    private HitMapper hitMapper;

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
     * Метод сервиса для добавления точки в базу данных.
     *
     * @param username имя пользователя.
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

    /**
     * Метод сервиса для добавления страницы попаданий из базы данных.
     *
     * @param username имя пользователя.
     * @param getHitsPageRequest DTO с данными для получения страницы попаданий.
     * @return результат добавления.
     */
    public GetHitsPageResponse getPageOfHits(String username, GetHitsPageRequest getHitsPageRequest) {
        List<HitDTO> hits = hitsRepository.findPageOfHitsByUsername(
                username,
                getHitsPageRequest.getLimit(),
                getHitsPageRequest.getOffset())
                .stream()
                .map(h -> hitMapper.toDTO(h))
                .toList();

        return new GetHitsPageResponse(200, hits);
    }

    /**
     * Метод сервиса для добавления подсчёта попаданий конкретного пользователя из базы данных.
     *
     * @param username имя пользователя.
     * @return количество попаданий.
     */
    public GetHitsAmountResponse getHitsAmount(String username) {
        return new GetHitsAmountResponse(200, hitsRepository.countHitsToUserWithUsername(username));
    }
}