package com.triforce.model;

// Tipos de actividades dentro de un evento
public enum TipoActividad {
    CHARLA("Charla"),
    TALLER("Taller"),
    DEBATE("Debate"),
    OTRA("Otra");
    
    private final String descripcion;
    
    TipoActividad(String descripcion) {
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
