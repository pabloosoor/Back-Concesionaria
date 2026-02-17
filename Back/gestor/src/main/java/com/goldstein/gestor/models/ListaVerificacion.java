package com.goldstein.gestor.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;



@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "lista_verificacion")
public class ListaVerificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "planilla_vehiculo_id", nullable = false)
    @ToString.Exclude
    private PlanillaVehiculo planillaVehiculo;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String item;

    @Column(nullable = false)
    private boolean completado;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "resultado", nullable = false)
    private com.goldstein.gestor.enums.ResultadoVerificacion resultado;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
