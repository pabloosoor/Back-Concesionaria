package com.goldstein.gestor.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlanillaObservacionesDTO extends PlanillaVehiculoDTO {
    private String comentarioMecanico;
    private String comentarioCliente;
}
