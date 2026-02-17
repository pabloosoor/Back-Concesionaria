// Archivo: src/main/java/com/goldstein/gestor/models/PlanillaVehiculo.java
package com.goldstein.gestor.models;

import com.goldstein.gestor.enums.TipoPlanilla;
import jakarta.persistence.*;
import lombok.ToString;

import java.time.LocalDate;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "tipo_planilla")
public class PlanillaVehiculo { // <-- Recuerda quitar 'abstract'
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_planilla", insertable = false, updatable = false)
    private TipoPlanilla tipoPlanilla;

    // --- RELACIÓN CORREGIDA ---
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrada_id", nullable = false)
    @ToString.Exclude
    private Entrada entrada;
    // ------------------------

    private LocalDate fechaCreacion;
    private String creadoPor;
    private String observacionGeneral;
    private String estado;

    @OneToMany(mappedBy = "planillaVehiculo", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<ListaVerificacion> itemsVerificacion;

    // --- Getters y Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    // Get/Set de TipoPlanilla (Corregido a TipoPlanilla, no String)
    public TipoPlanilla getTipoPlanilla() { return tipoPlanilla; }
    public void setTipoPlanilla(TipoPlanilla tipoPlanilla) { this.tipoPlanilla = tipoPlanilla; }

    public Entrada getEntrada() { return entrada; }
    public void setEntrada(Entrada entrada) { this.entrada = entrada; }

    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDate fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    public String getCreadoPor() { return creadoPor; }
    public void setCreadoPor(String creadoPor) { this.creadoPor = creadoPor; }
    public String getObservacionGeneral() { return observacionGeneral; }
    public void setObservacionGeneral(String observacionGeneral) { this.observacionGeneral = observacionGeneral; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public List<ListaVerificacion> getItemsVerificacion() { return itemsVerificacion; }
    public void setItemsVerificacion(List<ListaVerificacion> itemsVerificacion) { this.itemsVerificacion = itemsVerificacion; }
}