package com.goldstein.gestor.enums;

public enum TipoParte {
    MECANICA("Mecánica"),
    ELECTRICA("Eléctrica"),
    CARROCERIA("Carrocería"),
    INTERIOR("Interior"),
    OTRO("Otro");

    private final String descripcion;

    TipoParte(String descripcion) {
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

