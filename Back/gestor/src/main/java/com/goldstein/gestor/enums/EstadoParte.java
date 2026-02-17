package com.goldstein.gestor.enums;

public enum EstadoParte {
    SOLICITADA("Solicitada"),
    EN_TALLER("En taller"),
    INSTALADA("Instalada"),
    DEVUELTA("Devuelta"),
    DESCARTADA("Descartada");

    private final String descripcion;

    EstadoParte(String descripcion) {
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

