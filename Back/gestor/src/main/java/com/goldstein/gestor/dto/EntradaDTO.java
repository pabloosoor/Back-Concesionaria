// Archivo: src/main/java/com/goldstein/gestor/dto/EntradaDTO.java
package com.goldstein.gestor.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EntradaDTO {
    private Long id;
    private Long vehiculoId;
    private LocalDateTime fechaEntrada;
    private String descripcion;
    private boolean activa;
}