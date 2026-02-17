package com.goldstein.gestor.enums;

public enum TipoTelefono {
    CELULAR("Celular"),
    FIJO("Fijo"),
    LABORAL("Laboral"),
    OTRO("Otro");

    private final String descripcion;

    TipoTelefono(String descripcion) {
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

