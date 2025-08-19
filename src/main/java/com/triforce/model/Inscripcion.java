package com.triforce.model;

// Clase que representa una Inscripción (une Participante con Evento)
public class Inscripcion {
    // Atributos
    private String correoParticipante;   // Email del participante
    private String codigoEvento;         // Código del evento
    private TipoInscripcion tipo;        // ASISTENTE, CONFERENCISTA, etc.
    private boolean validada;            // Si ya pagó y está confirmado
    
    // Constructor vacío
    public Inscripcion() {
        this.validada = false;  // Por defecto no está validada
    }
    
    // Constructor con datos
    public Inscripcion(String correoParticipante, String codigoEvento, 
                      TipoInscripcion tipo) {
        this.correoParticipante = correoParticipante;
        this.codigoEvento = codigoEvento;
        this.tipo = tipo;
        this.validada = false;  // Inicia sin validar
    }
    
    // Getters y Setters
    public String getCorreoParticipante() {
        return correoParticipante;
    }
    
    public void setCorreoParticipante(String correoParticipante) {
        this.correoParticipante = correoParticipante;
    }
    
    public String getCodigoEvento() {
        return codigoEvento;
    }
    
    public void setCodigoEvento(String codigoEvento) {
        this.codigoEvento = codigoEvento;
    }
    
    public TipoInscripcion getTipo() {
        return tipo;
    }
    
    public void setTipo(TipoInscripcion tipo) {
        this.tipo = tipo;
    }
    
    public boolean isValidada() {
        return validada;
    }
    
    public void setValidada(boolean validada) {
        this.validada = validada;
    }
    
    @Override
    public String toString() {
        return correoParticipante + " - " + codigoEvento + 
               " (" + (validada ? "Validada" : "Pendiente") + ")";
    }
}
