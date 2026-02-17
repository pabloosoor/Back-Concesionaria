package com.goldstein.gestor.dto;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlanillaIngresoDTO extends PlanillaVehiculoDTO {
    private String nivelCombustible;
    private Boolean llaveEntregada;
    private Boolean documentacionEntregada;
    private List<EquipamientoItemDTO> itemsEquipamiento;
}

