package com.triforce.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Clase que representa un Pago
public class Pago {
    // Atributos
    private String correoParticipante;   // Quién pagó
    private String codigoEvento;         // Para qué evento
    private MetodoPago metodoPago;       // EFECTIVO, TARJETA, TRANSFERENCIA
    private double monto;                // Cuánto pagó
    private LocalDateTime fechaPago;     // Cuándo pagó
    
    // Constructor vacío
    public Pago() {
        this.fechaPago = LocalDateTime.now();  // Fecha actual
    }
    
    // Constructor con datos
    public Pago(String correoParticipante, String codigoEvento, 
               MetodoPago metodoPago, double monto) {
        this.correoParticipante = correoParticipante;
        this.codigoEvento = codigoEvento;
        this.metodoPago = metodoPago;
        this.monto = monto;
        this.fechaPago = LocalDateTime.now();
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
    
    public MetodoPago getMetodoPago() {
        return metodoPago;
    }
    
    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }
    
    public double getMonto() {
        return monto;
    }
    
    public void setMonto(double monto) {
        this.monto = monto;
    }
    
    public LocalDateTime getFechaPago() {
        return fechaPago;
    }
    
    public void setFechaPago(LocalDateTime fechaPago) {
        this.fechaPago = fechaPago;
    }
    
    // Método útil para formatear la fecha
    public String getFechaPagoFormateada() {
        if (fechaPago != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            return fechaPago.format(formatter);
        }
        return "";
    }
    
    @Override
    public String toString() {
        return String.format("Pago: Q%.2f - %s - %s", 
                           monto, metodoPago, getFechaPagoFormateada());
    }
}
