package com.goldstein.gestor.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParteDTO {
    private Long id;
    private String nombreParte;
    private BigDecimal costo;
    private Integer cantidad;
    private LocalDateTime createdAt;
    private com.goldstein.gestor.enums.TipoParte tipoParte;
    private com.goldstein.gestor.enums.EstadoParte estadoParte;

}
