package com.goldstein.gestor.mapper;

import org.springframework.stereotype.Component;
import com.goldstein.gestor.models.Parte;
import com.goldstein.gestor.dto.ParteDTO;

@Component
public class ParteMapper {

    public ParteDTO toDTO(Parte parte) {
        if (parte == null) return null;

        ParteDTO dto = new ParteDTO();
        dto.setId(parte.getId());
        dto.setNombreParte(parte.getNombreParte());
        dto.setCosto(parte.getCosto());
        dto.setCantidad(parte.getCantidad());
        dto.setTipoParte(parte.getTipoParte());
        dto.setEstadoParte(parte.getEstadoParte());
        return dto;
    }

    public Parte toEntity(ParteDTO dto) {
        if (dto == null) return null;

        Parte parte = new Parte();
        parte.setId(dto.getId());
        parte.setNombreParte(dto.getNombreParte());
        parte.setCosto(dto.getCosto());
        parte.setCantidad(dto.getCantidad());
        parte.setTipoParte(dto.getTipoParte());
        parte.setEstadoParte(dto.getEstadoParte());
        return parte;
    }
}
