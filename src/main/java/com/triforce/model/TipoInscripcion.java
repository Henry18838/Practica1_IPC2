package com.triforce.model;

// Roles que puede tener alguien en un evento
public enum TipoInscripcion {
    ASISTENTE("Asistente"),        // Solo va a escuchar
    CONFERENCISTA("Conferencista"), // Va a dar charla
    TALLERISTA("Tallerista"),      // Va a dar taller
    OTRO("Otro");                   // Otro rol
    
    private final String descripcion;
    
    TipoInscripcion(String descripcion) {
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
