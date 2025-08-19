package com.triforce.model;

// Tipos de participantes permitidos
public enum TipoParticipante {
    ESTUDIANTE("Estudiante"),
    PROFESIONAL("Profesional"),
    INVITADO("Invitado");
    
    private final String descripcion;
    
    TipoParticipante(String descripcion) {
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
