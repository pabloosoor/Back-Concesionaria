package com.goldstein.gestor.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class TelefonoClienteDTO {
    private Long id;
    private String telefono;
    private String tipo;
    private LocalDateTime createdAt;
    private com.goldstein.gestor.enums.TipoTelefono tipoTelefono;

}
