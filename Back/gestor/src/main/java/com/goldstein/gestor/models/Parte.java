package com.goldstein.gestor.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * Entidad Parte
 * Representa las partes o repuestos utilizados o asociados a una entrada (servicio o reparación).
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "partes")
public class Parte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrada_id", nullable = false)
    @ToString.Exclude
    private Entrada entrada;

    @Column(name = "nombre_parte", nullable = false)
    private String nombreParte;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal costo;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_parte", nullable = false)
    private com.goldstein.gestor.enums.TipoParte tipoParte;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_parte", nullable = false)
    private com.goldstein.gestor.enums.EstadoParte estadoParte;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
