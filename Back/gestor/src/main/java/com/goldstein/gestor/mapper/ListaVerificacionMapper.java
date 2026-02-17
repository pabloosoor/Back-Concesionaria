package com.goldstein.gestor.mapper;

import org.springframework.stereotype.Component;
import com.goldstein.gestor.models.ListaVerificacion;
import com.goldstein.gestor.dto.ListaVerificacionDTO;

@Component
public class ListaVerificacionMapper {

    public ListaVerificacionDTO toDTO(ListaVerificacion lista) {
        if (lista == null) return null;

        ListaVerificacionDTO dto = new ListaVerificacionDTO();
        dto.setId(lista.getId());
        dto.setItem(lista.getItem());
        dto.setCompletado(lista.isCompletado());
        dto.setResultado(lista.getResultado());
        return dto;
    }

    public ListaVerificacion toEntity(ListaVerificacionDTO dto) {
        if (dto == null) return null;

        ListaVerificacion lista = new ListaVerificacion();
        lista.setId(dto.getId());
        lista.setItem(dto.getItem());
        lista.setCompletado(dto.isCompletado());
        lista.setResultado(dto.getResultado());
        return lista;
    }
}
