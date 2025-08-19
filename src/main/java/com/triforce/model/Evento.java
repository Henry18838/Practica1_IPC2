package com.triforce.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

// Clase que representa un Evento
public class Evento {
    // Atributos (características del evento)
    private String codigo;              // EVT-00000001
    private LocalDate fecha;            // Fecha del evento
    private TipoEvento tipo;            // CHARLA, CONGRESO, etc.
    private String titulo;              // Nombre del evento
    private String ubicacion;           // Donde será
    private int cupoMaximo;             // Cuántas personas máximo
    private double costoInscripcion;    // Precio (0 si es gratis)
    
    // Constructor vacío (para crear un evento vacío)
    public Evento() {
    }
    
    // Constructor con todos los datos
    public Evento(String codigo, LocalDate fecha, TipoEvento tipo, 
                  String titulo, String ubicacion, int cupoMaximo, 
                  double costoInscripcion) {
        this.codigo = codigo;
        this.fecha = fecha;
        this.tipo = tipo;
        this.titulo = titulo;
        this.ubicacion = ubicacion;
        this.cupoMaximo = cupoMaximo;
        this.costoInscripcion = costoInscripcion;
    }
    
    // Getters y Setters (para obtener y modificar los valores)
    public String getCodigo() {
        return codigo;
    }
    
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    public LocalDate getFecha() {
        return fecha;
    }
    
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    
    public TipoEvento getTipo() {
        return tipo;
    }
    
    public void setTipo(TipoEvento tipo) {
        this.tipo = tipo;
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public String getUbicacion() {
        return ubicacion;
    }
    
    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }
    
    public int getCupoMaximo() {
        return cupoMaximo;
    }
    
    public void setCupoMaximo(int cupoMaximo) {
        this.cupoMaximo = cupoMaximo;
    }
    
    public double getCostoInscripcion() {
        return costoInscripcion;
    }
    
    public void setCostoInscripcion(double costoInscripcion) {
        this.costoInscripcion = costoInscripcion;
    }
    
    // Método útil: convertir fecha a String formato dd/MM/yyyy
    public String getFechaFormateada() {
        if (fecha != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            return fecha.format(formatter);
        }
        return "";
    }
    
    // Método útil: verificar si el evento es gratuito
    public boolean esGratuito() {
        return costoInscripcion == 0.0;
    }
    
    @Override
    public String toString() {
        return codigo + " - " + titulo;
    }
}
