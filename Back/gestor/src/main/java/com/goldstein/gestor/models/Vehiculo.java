// Archivo: src/main/java/com/goldstein/gestor/models/Vehiculo.java
package com.goldstein.gestor.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate; // Import LocalDate
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "vehiculo")
public class Vehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    @ToString.Exclude
    private Cliente cliente;

    @Column(nullable = false, unique = true, length = 10)
    private String patente;

    // --- CAMPOS AGREGADOS ---
    @Column(nullable = false)
    private String marca;

    @Column(nullable = false)
    private String modelo;

    @Column(nullable = false)
    private Integer kilometraje;

    @Column(nullable = false)
    private Integer anio;

    @Column(length = 30)
    private String color;

    @Column(nullable = false)
    private String combustible;

    @Column(nullable = false)
    private String titular;

    @Column(nullable = false)
    private LocalDate fechaIngreso; // Usamos LocalDate para la fecha

    @Column(nullable = true) // Puede ser opcional?
    private String firmaRecepcionista;
    // --- FIN CAMPOS AGREGADOS ---

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estado_taller_id", nullable = false)
    private EstadoTaller estadoTaller;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estado_ventas_id", nullable = false)
    private EstadoVentas estadoVentas;

    @OneToMany(mappedBy = "vehiculo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<Entrada> entradas;


    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
        // Considera setear fechaIngreso aquí si no viene del DTO
        // if (this.fechaIngreso == null) {
        //     this.fechaIngreso = LocalDate.now();
        // }
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}