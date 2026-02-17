package com.goldstein.gestor.enums;

public enum ResultadoVerificacion {
    APROBADO("Aprobado"),
    OBSERVADO("Observado"),
    RECHAZADO("Rechazado"),
    NO_APLICA("No aplica");

    private final String descripcion;

    ResultadoVerificacion(String descripcion) {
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

