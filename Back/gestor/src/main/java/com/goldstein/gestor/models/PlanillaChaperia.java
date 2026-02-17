package com.goldstein.gestor.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@DiscriminatorValue("CHAPERIA")
public class PlanillaChaperia extends PlanillaVehiculo {
    private Boolean golpeFrontal;
    private Boolean golpeTrasero;
    private String descripcionDanios;

    // Getters y Setters
    public Boolean getGolpeFrontal() { return golpeFrontal; }
    public void setGolpeFrontal(Boolean golpeFrontal) { this.golpeFrontal = golpeFrontal; }
    public Boolean getGolpeTrasero() { return golpeTrasero; }
    public void setGolpeTrasero(Boolean golpeTrasero) { this.golpeTrasero = golpeTrasero; }
    public String getDescripcionDanios() { return descripcionDanios; }
    public void setDescripcionDanios(String descripcionDanios) { this.descripcionDanios = descripcionDanios; }
}
