// Archivo: com/goldstein/gestor/mapper/TelefonoClienteMapper.java
package com.goldstein.gestor.mapper;

import com.goldstein.gestor.dto.TelefonoClienteDTO;
import com.goldstein.gestor.models.TelefonoCliente;
import org.springframework.stereotype.Component;

@Component
public class TelefonoClienteMapper {

    public TelefonoClienteDTO toDTO(TelefonoCliente telefono) {
        if (telefono == null) return null;

        TelefonoClienteDTO dto = new TelefonoClienteDTO();
        dto.setId(telefono.getId());
        dto.setTelefono(telefono.getTelefono());
        // dto.setTipo(telefono.getTipo()); // <-- ELIMINADO
        dto.setTipoTelefono(telefono.getTipoTelefono());
        return dto;
    }

    public TelefonoCliente toEntity(TelefonoClienteDTO dto) {
        if (dto == null) return null;

        TelefonoCliente telefono = new TelefonoCliente();
        telefono.setId(dto.getId());
        telefono.setTelefono(dto.getTelefono());
        // telefono.setTipo(dto.getTipo()); // <-- ELIMINADO
        telefono.setTipoTelefono(dto.getTipoTelefono());
        return telefono;
    }
}