package com.goldstein.gestor.models;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "telefonos_clientes",
        uniqueConstraints = @UniqueConstraint(columnNames = {"cliente_id","telefono"}))
public class TelefonoCliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id",nullable = false)
    @ToString.Exclude
    private Cliente cliente;

    @Column(nullable = false)
    private String telefono;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, name = "tipo_telefono", nullable = false)
    private com.goldstein.gestor.enums.TipoTelefono tipoTelefono;

    @Column(name = "created_at", nullable = false,updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate(){
        this.createdAt = LocalDateTime.now();
    }



}
