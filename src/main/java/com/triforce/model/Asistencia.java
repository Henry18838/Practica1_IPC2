package com.triforce.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Clase que representa la Asistencia a una Actividad
public class Asistencia {
    // Atributos
    private String correoParticipante;   // Quién asistió
    private String codigoActividad;      // A qué actividad
    private LocalDateTime fechaRegistro; // Cuándo se registró la asistencia
    
    // Constructor vacío
    public Asistencia() {
        this.fechaRegistro = LocalDateTime.now();
    }
    
    // Constructor con datos
    public Asistencia(String correoParticipante, String codigoActividad) {
        this.correoParticipante = correoParticipante;
        this.codigoActividad = codigoActividad;
        this.fechaRegistro = LocalDateTime.now();
    }
    
    // Getters y Setters
    public String getCorreoParticipante() {
        return correoParticipante;
    }
    
    public void setCorreoParticipante(String correoParticipante) {
        this.correoParticipante = correoParticipante;
    }
    
    public String getCodigoActividad() {
        return codigoActividad;
    }
    
    public void setCodigoActividad(String codigoActividad) {
        this.codigoActividad = codigoActividad;
    }
    
    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }
    
    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    // Método útil
    public String getFechaRegistroFormateada() {
        if (fechaRegistro != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            return fechaRegistro.format(formatter);
        }
        return "";
    }
    
    @Override
    public String toString() {
        return correoParticipante + " asistió a " + codigoActividad + 
               " el " + getFechaRegistroFormateada();
    }
}
