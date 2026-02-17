package com.goldstein.gestor.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlanillaChaperiaDTO extends PlanillaVehiculoDTO {
    private Boolean golpeFrontal;
    private Boolean golpeTrasero;
    private String descripcionDanios;
}
