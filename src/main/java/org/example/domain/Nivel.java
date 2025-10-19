package org.example.domain;

public enum Nivel {
    NORMIE("Normie total 😢"),
    SOFT_CHAD("Soft Chad"),
    CHAD("Chad"),
    STONE_CHAD("Stone Chad definitivo 💪");

    private final String descripcion;

    Nivel(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
