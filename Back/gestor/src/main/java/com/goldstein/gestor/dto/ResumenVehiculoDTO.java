package com.goldstein.gestor.dto;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class ResumenVehiculoDTO {
    private String estadoTaller;
    private String estadoVentas;
    private int observacionesAbiertas;
    private int danosChaperia;
    private int porcentajeVerificacion; // Ej: 80 (para 80%)
}