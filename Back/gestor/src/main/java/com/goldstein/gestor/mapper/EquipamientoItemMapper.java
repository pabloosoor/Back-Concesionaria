// Archivo: src/main/java/com/goldstein/gestor/mapper/EquipamientoItemMapper.java
package com.goldstein.gestor.mapper;

import com.goldstein.gestor.dto.EquipamientoItemDTO;
import com.goldstein.gestor.models.EquipamientoItem;
import org.springframework.stereotype.Component;

@Component
public class EquipamientoItemMapper {

    public EquipamientoItemDTO toDTO(EquipamientoItem entity) {
        if (entity == null) return null;
        EquipamientoItemDTO dto = new EquipamientoItemDTO();
        dto.setId(entity.getId());
        dto.setItem(entity.getItem());
        dto.setPresente(entity.isPresente());
        dto.setObservaciones(entity.getObservaciones());
        return dto;
    }

    public EquipamientoItem toEntity(EquipamientoItemDTO dto) {
        if (dto == null) return null;
        EquipamientoItem entity = new EquipamientoItem();
        entity.setId(dto.getId());
        entity.setItem(dto.getItem());
        entity.setPresente(dto.getPresente());
        entity.setObservaciones(dto.getObservaciones());
        // La relación con PlanillaIngreso se asigna en el service
        return entity;
    }
}