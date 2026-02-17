package com.goldstein.gestor.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@DiscriminatorValue("OBSERVACIONES")
public class PlanillaObservaciones extends PlanillaVehiculo {
    private String comentarioMecanico;
    private String comentarioCliente;

    // Getters y Setters
    public String getComentarioMecanico() { return comentarioMecanico; }
    public void setComentarioMecanico(String comentarioMecanico) { this.comentarioMecanico = comentarioMecanico; }
    public String getComentarioCliente() { return comentarioCliente; }
    public void setComentarioCliente(String comentarioCliente) { this.comentarioCliente = comentarioCliente; }
}
