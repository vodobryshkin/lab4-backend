package com.vdska.lab4backend.service.hits;

import jakarta.ejb.Stateless;
import lombok.Setter;
import ru.ifmo.se.gmt.geometry.areas.interfaces.Area;
import ru.ifmo.se.gmt.geometry.model.Point;

import java.math.BigDecimal;

/**
 * Класс для упрощения процесса проверки на вхождение точки в область.
 */
@Stateless
public class AreaContext {
    @Setter
    private Area geometryArea;

    /**
     * Метод для запуска проверок на вхождение внутрь области.
     *
     * @param x координата x точка для проверки.
     * @param y координата y точка для проверки.
     * @return информацию входит ли точка в область (true) или нет (false).
     */
    public boolean execute(String x, String y) {
        return geometryArea.checkPoint(new Point(new BigDecimal(x), new BigDecimal(y)));
    }
}
