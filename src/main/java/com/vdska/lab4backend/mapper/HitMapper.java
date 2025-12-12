package com.vdska.lab4backend.mapper;

import com.vdska.lab4backend.dto.entity.HitDTO;
import com.vdska.lab4backend.entity.Hit;
import jakarta.ejb.Stateless;
import jakarta.inject.Named;

@Stateless
@Named("hitMapper")
public class HitMapper {
    public HitDTO toDTO(Hit hit) {
        return new HitDTO(hit.getX(), hit.getY(), hit.getR(), hit.isStatus(), hit.getDateTime());
    }
}
