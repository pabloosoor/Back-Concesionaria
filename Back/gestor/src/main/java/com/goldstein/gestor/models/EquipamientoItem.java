package com.goldstein.gestor.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "equipamiento_items")
public class EquipamientoItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "planilla_ingreso_id", nullable = false)
    @ToString.Exclude
    private PlanillaIngreso planillaIngreso;

    @Column(nullable = false)
    private String item; // Ej: "Balizas", "Rueda de auxilio"

    @Column(nullable = false)
    private boolean presente;

    @Column
    private String observaciones;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}