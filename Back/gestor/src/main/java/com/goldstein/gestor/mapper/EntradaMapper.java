// Archivo: src/main/java/com/goldstein/gestor/mapper/EntradaMapper.java
package com.goldstein.gestor.mapper;

import org.springframework.stereotype.Component;
import com.goldstein.gestor.models.Entrada;
import com.goldstein.gestor.dto.EntradaDTO;

@Component
public class EntradaMapper {

    public EntradaDTO toDTO(Entrada entity) {
        if (entity == null) return null;
        return EntradaDTO.builder()
                .id(entity.getId())
                .vehiculoId(entity.getVehiculo() != null ? entity.getVehiculo().getId() : null)
                .fechaEntrada(entity.getFechaEntrada())
                .descripcion(entity.getDescripcion())
                .activa(entity.isActiva()) // <-- CAMPO AGREGADO
                .build();
    }

    public Entrada toEntity(EntradaDTO dto) {
        if (dto == null) return null;
        Entrada entity = new Entrada();
        entity.setId(dto.getId());
        entity.setFechaEntrada(dto.getFechaEntrada());
        entity.setDescripcion(dto.getDescripcion());
        entity.setActiva(dto.isActiva()); // <-- CAMPO AGREGADO
        // La relación con Vehiculo se asigna en el service
        return entity;
    }
}