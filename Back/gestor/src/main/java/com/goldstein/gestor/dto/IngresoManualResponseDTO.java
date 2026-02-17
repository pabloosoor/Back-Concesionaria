package com.goldstein.gestor.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class IngresoManualResponseDTO {
    private Long entradaId;
    private Long planillaIngresoId;
    private Long planillaVehiculoId;
    private Long planillaChaperiaId;
    private Long planillaObservacionesId;
}