package com.triforce.model;

// Clase que representa un Participante
public class Participante {
    // Atributos
    private String nombreCompleto;      // Nombre de la persona
    private TipoParticipante tipo;      // ESTUDIANTE, PROFESIONAL, INVITADO
    private String institucion;         // De dónde viene
    private String correoElectronico;   // Email (único para cada persona)
    
    // Constructor vacío
    public Participante() {
    }
    
    // Constructor con todos los datos
    public Participante(String nombreCompleto, TipoParticipante tipo, 
                       String institucion, String correoElectronico) {
        this.nombreCompleto = nombreCompleto;
        this.tipo = tipo;
        this.institucion = institucion;
        this.correoElectronico = correoElectronico;
    }
    
    // Getters y Setters
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
    
    public TipoParticipante getTipo() {
        return tipo;
    }
    
    public void setTipo(TipoParticipante tipo) {
        this.tipo = tipo;
    }
    
    public String getInstitucion() {
        return institucion;
    }
    
    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }
    
    public String getCorreoElectronico() {
        return correoElectronico;
    }
    
    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }
    
    @Override
    public String toString() {
        return nombreCompleto + " (" + correoElectronico + ")";
    }
}
