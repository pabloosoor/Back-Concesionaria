// Archivo: src/main/java/com/goldstein/gestor/dto/EquipamientoItemDTO.java
package com.goldstein.gestor.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Data
public class EquipamientoItemDTO {
    private Long id;
    @NotNull
    @Size(min = 1, max = 255)
    private String item;
    @NotNull
    private Boolean presente;
    private String observaciones;
}