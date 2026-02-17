// Archivo: com/goldstein/gestor/mapper/PlanillaChaperiaMapper.java
package com.goldstein.gestor.mapper;

import com.goldstein.gestor.dto.PlanillaChaperiaDTO;
import com.goldstein.gestor.dto.PlanillaVehiculoDTO;
import com.goldstein.gestor.models.PlanillaChaperia;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PlanillaChaperiaMapper {

    @Autowired
    private PlanillaVehiculoMapper baseMapper;

    // El toDTO está bien, aunque es verboso. Lo dejamos.
    public PlanillaChaperiaDTO toDTO(PlanillaChaperia entity) {
        if (entity == null) return null;
        PlanillaVehiculoDTO baseDto = baseMapper.toDTO(entity);
        PlanillaChaperiaDTO dto = new PlanillaChaperiaDTO();

        // Copia de campos base (Esto es lo que mencionaste como duplicado)
        dto.setId(baseDto.getId());
        dto.setFechaCreacion(baseDto.getFechaCreacion());
        dto.setCreadoPor(baseDto.getCreadoPor());
        dto.setObservacionGeneral(baseDto.getObservacionGeneral());
        dto.setEstado(baseDto.getEstado());
        dto.setVehiculoId(baseDto.getVehiculoId());
        dto.setTipoPlanilla(baseDto.getTipoPlanilla());

        // Campos hijos
        dto.setGolpeFrontal(entity.getGolpeFrontal());
        dto.setGolpeTrasero(entity.getGolpeTrasero());
        dto.setDescripcionDanios(entity.getDescripcionDanios());
        return dto;
    }

    // --- 'toEntity' CORREGIDO ---
    public PlanillaChaperia toEntity(PlanillaChaperiaDTO dto) {
        if (dto == null) return null;

        PlanillaChaperia entity = new PlanillaChaperia();

        // 1. Usar el Helper para campos base
        baseMapper.updateEntityFromDto(entity, dto);

        // 2. Setear campos hijos
        entity.setGolpeFrontal(dto.getGolpeFrontal());
        entity.setGolpeTrasero(dto.getGolpeTrasero());
        entity.setDescripcionDanios(dto.getDescripcionDanios());

        // El Vehiculo y TipoPlanilla se asignan en el Service
        return entity;
    }
}