package com.triforce.model;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

// Clase que representa una Actividad dentro de un Evento
public class Actividad {
    // Atributos
    private String codigo;              // ACT-00000001
    private String codigoEvento;        // A qué evento pertenece
    private TipoActividad tipo;         // CHARLA, TALLER, etc.
    private String titulo;              // Nombre de la actividad
    private String correoEncargado;     // Quién la imparte
    private LocalTime horaInicio;       // Hora de inicio
    private LocalTime horaFin;          // Hora de fin
    private int cupoMaximo;             // Cuántas personas máximo
    
    // Constructor vacío
    public Actividad() {
    }
    
    // Constructor con datos
    public Actividad(String codigo, String codigoEvento, TipoActividad tipo,
                    String titulo, String correoEncargado, LocalTime horaInicio,
                    LocalTime horaFin, int cupoMaximo) {
        this.codigo = codigo;
        this.codigoEvento = codigoEvento;
        this.tipo = tipo;
        this.titulo = titulo;
        this.correoEncargado = correoEncargado;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.cupoMaximo = cupoMaximo;
    }
    
    // Getters y Setters
    public String getCodigo() {
        return codigo;
    }
    
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    public String getCodigoEvento() {
        return codigoEvento;
    }
    
    public void setCodigoEvento(String codigoEvento) {
        this.codigoEvento = codigoEvento;
    }
    
    public TipoActividad getTipo() {
        return tipo;
    }
    
    public void setTipo(TipoActividad tipo) {
        this.tipo = tipo;
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public String getCorreoEncargado() {
        return correoEncargado;
    }
    
    public void setCorreoEncargado(String correoEncargado) {
        this.correoEncargado = correoEncargado;
    }
    
    public LocalTime getHoraInicio() {
        return horaInicio;
    }
    
    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }
    
    public LocalTime getHoraFin() {
        return horaFin;
    }
    
    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }
    
    public int getCupoMaximo() {
        return cupoMaximo;
    }
    
    public void setCupoMaximo(int cupoMaximo) {
        this.cupoMaximo = cupoMaximo;
    }
    
    // Métodos útiles
    public String getHoraInicioFormateada() {
        if (horaInicio != null) {
            return horaInicio.format(DateTimeFormatter.ofPattern("HH:mm"));
        }
        return "";
    }
    
    public String getHoraFinFormateada() {
        if (horaFin != null) {
            return horaFin.format(DateTimeFormatter.ofPattern("HH:mm"));
        }
        return "";
    }
    
    @Override
    public String toString() {
        return codigo + " - " + titulo + " (" + getHoraInicioFormateada() + 
               " - " + getHoraFinFormateada() + ")";
    }
}
