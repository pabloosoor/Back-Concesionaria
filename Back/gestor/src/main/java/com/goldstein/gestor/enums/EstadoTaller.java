package com.goldstein.gestor.enums;

public enum EstadoTaller {
    EN_ESPERA("En espera"),
    EN_REVISION("En revisión"),
    EN_REPARACION("En reparación"),
    FINALIZADO("Finalizado"),
    ENTREGADO("Entregado");

    private final String descripcion;

    EstadoTaller(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
