package com.triforce.gui;

import javax.swing.*;
import java.awt.*;
import com.triforce.model.*;
import java.util.ArrayList;
import java.util.List;

public class PagoFormDialog extends JDialog {
    // Lista temporal para guardar pagos
    private static List<Pago> listaPagos = new ArrayList<>();
    
    // Componentes del formulario
    private JComboBox<String> cmbInscripcion;
    private JComboBox<MetodoPago> cmbMetodoPago;
    private JSpinner spnMonto;
    private JLabel lblMontoRequerido;
    private JButton btnGuardar;
    private JButton btnCancelar;
    
    private double montoRequerido = 0.0;
    
    public PagoFormDialog(JFrame parent) {
        super(parent, "Registrar Pago", true);
        initComponents();
        cargarInscripciones();
        configurarVentana();
    }
    
    private void initComponents() {
        // Panel principal
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // ===== INSCRIPCIÓN =====
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(new JLabel("Inscripción:"), gbc);
        
        cmbInscripcion = new JComboBox<>();
        cmbInscripcion.setPreferredSize(new Dimension(350, 25));
        cmbInscripcion.addActionListener(e -> actualizarMontoRequerido());
        gbc.gridx = 1;
        mainPanel.add(cmbInscripcion, gbc);
        
        // ===== MONTO REQUERIDO =====
        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(new JLabel("Monto del Evento:"), gbc);
        
        lblMontoRequerido = new JLabel("Q 0.00");
        lblMontoRequerido.setFont(new Font("Arial", Font.BOLD, 14));
        lblMontoRequerido.setForeground(new Color(33, 150, 243));
        gbc.gridx = 1;
        mainPanel.add(lblMontoRequerido, gbc);
        
        // ===== MÉTODO DE PAGO =====
        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(new JLabel("Método de Pago:"), gbc);
        
        cmbMetodoPago = new JComboBox<>(MetodoPago.values());
        gbc.gridx = 1;
        mainPanel.add(cmbMetodoPago, gbc);
        
        // ===== MONTO A PAGAR =====
        gbc.gridx = 0; gbc.gridy = 3;
        mainPanel.add(new JLabel("Monto a Pagar (Q):"), gbc);
        
        SpinnerNumberModel modelMonto = new SpinnerNumberModel(0.0, 0.0, 99999.99, 0.50);
        spnMonto = new JSpinner(modelMonto);
        JSpinner.NumberEditor editor = new JSpinner.NumberEditor(spnMonto, "0.00");
        spnMonto.setEditor(editor);
        gbc.gridx = 1;
        mainPanel.add(spnMonto, gbc);
        
        // ===== PANEL DE BOTONES =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        btnGuardar = new JButton("Registrar Pago");
        btnGuardar.setBackground(new Color(76, 175, 80));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.addActionListener(e -> guardarPago());
        
        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(new Color(244, 67, 54));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.addActionListener(e -> dispose());
        
        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnCancelar);
        
        // Agregar paneles
        setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void cargarInscripciones() {
        cmbInscripcion.removeAllItems();
        List<Inscripcion> inscripciones = InscripcionFormDialog.getListaInscripciones();
        
        // Filtrar solo inscripciones no validadas
        List<Inscripcion> pendientes = new ArrayList<>();
        for (Inscripcion i : inscripciones) {
            if (!i.isValidada()) {
                // Verificar si ya tiene pago
                boolean tienePago = false;
                for (Pago p : listaPagos) {
                    if (p.getCorreoParticipante().equals(i.getCorreoParticipante()) &&
                        p.getCodigoEvento().equals(i.getCodigoEvento())) {
                        tienePago = true;
                        break;
                    }
                }
                
                if (!tienePago) {
                    pendientes.add(i);
                }
            }
        }
        
        if (pendientes.isEmpty()) {
            cmbInscripcion.addItem("-- No hay inscripciones pendientes de pago --");
            btnGuardar.setEnabled(false);
        } else {
            for (Inscripcion i : pendientes) {
                String item = i.getCorreoParticipante() + " | " + i.getCodigoEvento() + " | " + i.getTipo();
                cmbInscripcion.addItem(item);
            }
            btnGuardar.setEnabled(true);
        }
    }
    
    private void actualizarMontoRequerido() {
        String seleccion = (String) cmbInscripcion.getSelectedItem();
        
        if (seleccion == null || seleccion.startsWith("--")) {
            lblMontoRequerido.setText("Q 0.00");
            spnMonto.setValue(0.0);
            montoRequerido = 0.0;
            return;
        }
        
        // Extraer código del evento de la selección
        String codigoEvento = seleccion.split(" \\| ")[1];
        
        // Buscar el evento para obtener el costo
        List<Evento> eventos = EventoFormDialog.getListaEventos();
        for (Evento e : eventos) {
            if (e.getCodigo().equals(codigoEvento)) {
                montoRequerido = e.getCostoInscripcion();
                lblMontoRequerido.setText(String.format("Q %.2f", montoRequerido));
                spnMonto.setValue(montoRequerido);
                
                if (montoRequerido == 0.0) {
                    lblMontoRequerido.setText("Q 0.00 (EVENTO GRATUITO)");
                    lblMontoRequerido.setForeground(new Color(76, 175, 80));
                } else {
                    lblMontoRequerido.setForeground(new Color(33, 150, 243));
                }
                break;
            }
        }
    }
    
    private void guardarPago() {
        try {
            String seleccion = (String) cmbInscripcion.getSelectedItem();
            
            if (seleccion == null || seleccion.startsWith("--")) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar una inscripción válida");
                return;
            }
            
            // Extraer datos de la selección
            String[] partes = seleccion.split(" \\| ");
            String correo = partes[0];
            String codigoEvento = partes[1];
            
            double montoPagado = (Double) spnMonto.getValue();
            
            // Validar monto
            if (montoPagado < 0) {
                JOptionPane.showMessageDialog(this, "El monto no puede ser negativo");
                return;
            }
            
            if (montoRequerido > 0 && montoPagado < montoRequerido) {
                int respuesta = JOptionPane.showConfirmDialog(this,
                    String.format("El monto pagado (Q%.2f) es menor al requerido (Q%.2f).\n¿Desea continuar?",
                                montoPagado, montoRequerido),
                    "Confirmar pago parcial",
                    JOptionPane.YES_NO_OPTION);
                
                if (respuesta != JOptionPane.YES_OPTION) {
                    return;
                }
            }
            
            // Crear el pago
            Pago pago = new Pago();
            pago.setCorreoParticipante(correo);
            pago.setCodigoEvento(codigoEvento);
            pago.setMetodoPago((MetodoPago) cmbMetodoPago.getSelectedItem());
            pago.setMonto(montoPagado);
            
            // Agregar a la lista
            listaPagos.add(pago);
            
            // Validar la inscripción si el pago es completo o el evento es gratuito
            if (montoPagado >= montoRequerido) {
                List<Inscripcion> inscripciones = InscripcionFormDialog.getListaInscripciones();
                for (Inscripcion i : inscripciones) {
                    if (i.getCorreoParticipante().equals(correo) && 
                        i.getCodigoEvento().equals(codigoEvento)) {
                        i.setValidada(true);
                        break;
                    }
                }
            }
            
            String mensaje = String.format(
                "Pago registrado exitosamente\n" +
                "Participante: %s\n" +
                "Evento: %s\n" +
                "Monto: Q%.2f\n" +
                "Método: %s\n" +
                "Estado: %s",
                correo, codigoEvento, montoPagado, 
                cmbMetodoPago.getSelectedItem(),
                (montoPagado >= montoRequerido) ? "INSCRIPCIÓN VALIDADA" : "PAGO PARCIAL"
            );
            
            JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            dispose();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al registrar el pago: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void configurarVentana() {
        pack();
        setLocationRelativeTo(getParent());
        setResizable(false);
    }
    
    // Método estático para obtener la lista
    public static List<Pago> getListaPagos() {
        return listaPagos;
    }
}
