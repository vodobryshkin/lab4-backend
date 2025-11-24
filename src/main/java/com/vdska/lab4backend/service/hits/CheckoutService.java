package com.vdska.lab4backend.service.hits;

import com.vdska.lab4backend.aop.logging.LoggedClass;
import com.vdska.lab4backend.dto.request.AddPointRequest;
import com.vdska.lab4backend.dto.response.AddPointResponse;
import com.vdska.lab4backend.entity.Hit;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import ru.ifmo.se.gmt.geometry.areas.factory.AreaFactory;
import ru.ifmo.se.gmt.geometry.areas.interfaces.Area;
import ru.ifmo.se.gmt.parser.JsonAreasConfigParser;
import ru.ifmo.se.gmt.request.implementations.messages.AreasRequest;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

/**
 * Класс для реализации бизнес-логики лабораторной работы.
 * Проверяет вхождение точки в области.
 */
@Stateless
@Named(value = "checkoutService")
@LoggedClass
public class CheckoutService {
    @Inject
    private AreaContext areaContext;
    private AreasRequest areasRequest;

    public void setAreasRequest(String configName) throws IOException {
        areasRequest = new JsonAreasConfigParser().parse(configName);
    }

    /**
     * Метод для запуска проверок на запрос
     * Каждый раз устанавливаем область в AreaContext и он её проверяет.
     * Если точка лежит хоть в одной из областей, то status=true и нет смысла смотреть вхождение дальше.
     * Сначала, используя фабрику областей, формируется список всех областей. Затем в цикле каждый раз в areaContext
     * устанавливается новая область и происходит проверка вхождения.
     *
     * @param request запрос для проверки.
     * @return информацию входит ли точка в область (true) или нет (false).
     */
    public AddPointResponse checkRequest(AddPointRequest request) {
        List<Area> areaList = new AreaFactory().createAreas(areasRequest, new BigDecimal(request.getR()));
        boolean status = false;

        for (Area area: areaList) {
            areaContext.setGeometryArea(area);

            if (areaContext.execute(request.getX(), request.getY())) {
                status = true;
                break;
            }
        }

        Hit hit = new Hit(request.getX(), request.getY(), request.getR(), status);

        return new AddPointResponse(200, "HIT_ADDED", hit, null);
    }
}
