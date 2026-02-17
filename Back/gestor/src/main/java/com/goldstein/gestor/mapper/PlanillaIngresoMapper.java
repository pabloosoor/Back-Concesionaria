// Archivo: src/main/java/com/goldstein/gestor/mapper/PlanillaIngresoMapper.java
package com.goldstein.gestor.mapper;

import com.goldstein.gestor.models.EquipamientoItem;
import com.goldstein.gestor.models.PlanillaIngreso;
import java.util.stream.Collectors;
import com.goldstein.gestor.dto.PlanillaIngresoDTO;
import com.goldstein.gestor.dto.PlanillaVehiculoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class PlanillaIngresoMapper {

    @Autowired
    private PlanillaVehiculoMapper baseMapper;
    @Autowired
    private EquipamientoItemMapper equipamientoItemMapper;

    public PlanillaIngresoDTO toDTO(PlanillaIngreso entity) {
        if (entity == null) return null;

        PlanillaVehiculoDTO baseDto = baseMapper.toDTO(entity);
        PlanillaIngresoDTO dto = new PlanillaIngresoDTO();

        // Copia de campos base
        dto.setId(baseDto.getId());
        dto.setFechaCreacion(baseDto.getFechaCreacion());
        dto.setCreadoPor(baseDto.getCreadoPor());
        dto.setObservacionGeneral(baseDto.getObservacionGeneral());
        dto.setEstado(baseDto.getEstado());
        dto.setVehiculoId(baseDto.getVehiculoId());
        dto.setTipoPlanilla(baseDto.getTipoPlanilla());

        // campos hijos
        dto.setNivelCombustible(entity.getNivelCombustible());
        dto.setLlaveEntregada(entity.getLlaveEntregada());
        dto.setDocumentacionEntregada(entity.getDocumentacionEntregada());

        // Mapea la lista
        if (entity.getItemsEquipamiento() != null) {
            dto.setItemsEquipamiento(entity.getItemsEquipamiento().stream() // <-- Esto requiere el campo en el DTO
                    .map(equipamientoItemMapper::toDTO)
                    .collect(Collectors.toList()));
        }
        return dto;
    }

    public PlanillaIngreso toEntity(PlanillaIngresoDTO dto) {
        if (dto == null) return null;

        PlanillaIngreso entity = new PlanillaIngreso();

        // 1. Usar el Helper para campos base
        baseMapper.updateEntityFromDto(entity, dto);

        // 2. Mapea campos propios
        entity.setNivelCombustible(dto.getNivelCombustible());
        entity.setLlaveEntregada(dto.getLlaveEntregada());
        entity.setDocumentacionEntregada(dto.getDocumentacionEntregada());

        // 3. Mapea lista de equipamiento
        if (dto.getItemsEquipamiento() != null) { // <-- Esto requiere el campo en el DTO
            entity.setItemsEquipamiento(dto.getItemsEquipamiento().stream() // <-- Esto requiere el campo en el DTO
                    .map(equipamientoItemMapper::toEntity)
                    .peek(item -> item.setPlanillaIngreso(entity)) // <-- ¡Esto es correcto!
                    .collect(Collectors.toList()));
        }

        return entity;
    }
}