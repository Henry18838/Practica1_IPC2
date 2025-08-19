package com.triforce.model;

// ENUM = Lista de opciones fijas para tipos de evento
public enum TipoEvento {
    CHARLA("Charla"),           // Opción 1
    CONGRESO("Congreso"),       // Opción 2  
    TALLER("Taller"),           // Opción 3
    DEBATE("Debate");           // Opción 4
    
    private final String descripcion;  
    
    // Constructor - se ejecuta al crear cada opción
    TipoEvento(String descripcion) {
        this.descripcion = descripcion;
    }
    
    // Método para obtener la descripción
    public String getDescripcion() {
        return descripcion;
    }
    
    @Override
    public String toString() {
        return descripcion;
    }
}
