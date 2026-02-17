package com.goldstein.gestor.enums;

public enum EstadoVentas {
    DISPONIBLE("Disponible"),
    RESERVADO("Reservado"),
    VENDIDO("Vendido"),
    RETIRADO("Retirado");

    private final String descripcion;

    EstadoVentas(String descripcion) {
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
