// Archivo: src/main/java/com/goldstein/gestor/models/PlanillaIngreso.java
// (Versión modificada)

package com.goldstein.gestor.models;

import jakarta.persistence.*;
import lombok.ToString;
import java.util.List;

@Entity
@DiscriminatorValue("INGRESO")
public class PlanillaIngreso extends PlanillaVehiculo {
    private String nivelCombustible;
    private Boolean llaveEntregada;
    private Boolean documentacionEntregada;


    @OneToMany(mappedBy = "planillaIngreso", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<EquipamientoItem> itemsEquipamiento;


    public String getNivelCombustible() { return nivelCombustible; }
    public void setNivelCombustible(String nivelCombustible) { this.nivelCombustible = nivelCombustible; }
    public Boolean getLlaveEntregada() { return llaveEntregada; }
    public void setLlaveEntregada(Boolean llaveEntregada) { this.llaveEntregada = llaveEntregada; }
    public Boolean getDocumentacionEntregada() { return documentacionEntregada; }
    public void setDocumentacionEntregada(Boolean documentacionEntregada) { this.documentacionEntregada = documentacionEntregada; }

    public List<EquipamientoItem> getItemsEquipamiento() { return itemsEquipamiento; }
    public void setItemsEquipamiento(List<EquipamientoItem> items) { this.itemsEquipamiento = items; }
}