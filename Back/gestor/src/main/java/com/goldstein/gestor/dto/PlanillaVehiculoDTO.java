package com.goldstein.gestor.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlanillaVehiculoDTO {
    private Long id;
    private LocalDate fechaCreacion;
    private String creadoPor;
    private String observacionGeneral;
    private String estado;
    private Long vehiculoId;
    private String tipoPlanilla;
}
