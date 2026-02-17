// Archivo: src/main/java/com/goldstein/gestor/dto/IngresoManualRequestDTO.java
package com.goldstein.gestor.dto;

import lombok.Data;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@Data
public class IngresoManualRequestDTO {

    @NotNull
    @Valid
    private EntradaDTO entrada;


    @NotNull
    @Valid
    private PlanillaIngresoDTO planillaIngreso;

    @NotNull
    @Valid
    private PlanillaVehiculoDTO planillaVehiculo; // Checklist

    @NotNull
    @Valid
    private PlanillaChaperiaDTO planillaChaperia;

    @Valid // Observaciones es opcional
    private PlanillaObservacionesDTO planillaObservaciones;
}