// Archivo: src/main/java/com/goldstein/gestor/dto/VehiculoDTO.java
package com.goldstein.gestor.dto;

import com.goldstein.gestor.models.Entrada; // Asumo que tienes un DTO, si no, usa EntradaDTO
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class VehiculoDTO {

    // --- Campos Simples ---
    private Long id;
    private String patente;
    private String marca;
    private String modelo;
    private Integer kilometraje;
    private Integer anio;
    private String color;
    private String combustible;
    private String titular;
    private LocalDate fechaIngreso;
    private String firmaRecepcionista;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // --- Campos de Relación (Corregidos) ---
    private Long clienteId; // ID del cliente
    private String estadoTallerNombre; // Nombre del estado
    private String estadoVentasNombre; // Nombre del estado

    // --- Campos de Sub-Objetos (DTOs) ---
    private EntradaDTO entrada; // Asumo que tienes EntradaDTO

    // --- CAMPOS DE PLANILLA (ESTO ARREGLA EL ERROR) ---
    private PlanillaIngresoDTO planillaIngreso;
    private PlanillaVehiculoDTO planillaVehiculo;
    private PlanillaChaperiaDTO planillaChaperia;
    private PlanillaObservacionesDTO planillaObservaciones;
}