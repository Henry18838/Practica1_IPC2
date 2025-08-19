package com.triforce.gui;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import com.triforce.model.*;
import java.util.ArrayList;
import java.util.List;

public class EventoFormDialog extends JDialog {
    // Lista temporal para guardar eventos 
    private static List<Evento> listaEventos = new ArrayList<>();
    
    // Componentes del formulario
    private JTextField txtCodigo;
    private JTextField txtFecha;
    private JComboBox<TipoEvento> cmbTipo;
    private JTextField txtTitulo;
    private JTextArea txtUbicacion;
    private JSpinner spnCupo;
    private JSpinner spnCosto;
    private JButton btnGuardar;
    private JButton btnCancelar;
    
    public EventoFormDialog(JFrame parent) {
        super(parent, "Registro de Evento", true);
        initComponents();
        configurarVentana();
    }
    
    private void initComponents() {
        // Panel principal con borde
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // ===== CÓDIGO =====
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(new JLabel("Código:"), gbc);
        
        txtCodigo = new JTextField(20);
        txtCodigo.setToolTipText("Formato: EVT-00000001");
        // Generar código automático
        txtCodigo.setText(generarCodigoAutomatico());
        gbc.gridx = 1;
        mainPanel.add(txtCodigo, gbc);
        
        // ===== FECHA =====
        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(new JLabel("Fecha (dd/mm/aaaa):"), gbc);
        
        txtFecha = new JTextField(20);
        txtFecha.setToolTipText("Ejemplo: 25/08/2025");
        gbc.gridx = 1;
        mainPanel.add(txtFecha, gbc);
        
        // ===== TIPO DE EVENTO =====
        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(new JLabel("Tipo de Evento:"), gbc);
        
        cmbTipo = new JComboBox<>(TipoEvento.values());
        gbc.gridx = 1;
        mainPanel.add(cmbTipo, gbc);
        
        // ===== TÍTULO =====
        gbc.gridx = 0; gbc.gridy = 3;
        mainPanel.add(new JLabel("Título:"), gbc);
        
        txtTitulo = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(txtTitulo, gbc);
        
        // ===== UBICACIÓN =====
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.NORTH;
        mainPanel.add(new JLabel("Ubicación:"), gbc);
        
        txtUbicacion = new JTextArea(3, 20);
        txtUbicacion.setLineWrap(true);
        txtUbicacion.setWrapStyleWord(true);
        JScrollPane scrollUbicacion = new JScrollPane(txtUbicacion);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(scrollUbicacion, gbc);
        
        // ===== CUPO MÁXIMO =====
        gbc.gridx = 0; gbc.gridy = 5;
        mainPanel.add(new JLabel("Cupo Máximo:"), gbc);
        
        SpinnerNumberModel modelCupo = new SpinnerNumberModel(50, 1, 9999, 1);
        spnCupo = new JSpinner(modelCupo);
        gbc.gridx = 1;
        mainPanel.add(spnCupo, gbc);
        
        // ===== COSTO INSCRIPCIÓN =====
        gbc.gridx = 0; gbc.gridy = 6;
        mainPanel.add(new JLabel("Costo Inscripción (Q):"), gbc);
        
        SpinnerNumberModel modelCosto = new SpinnerNumberModel(0.0, 0.0, 99999.99, 0.50);
        spnCosto = new JSpinner(modelCosto);
        JSpinner.NumberEditor editor = new JSpinner.NumberEditor(spnCosto, "0.00");
        spnCosto.setEditor(editor);
        gbc.gridx = 1;
        mainPanel.add(spnCosto, gbc);
        
        // ===== PANEL DE BOTONES =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(new Color(76, 175, 80));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.addActionListener(e -> guardarEvento());
        
        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(new Color(244, 67, 54));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.addActionListener(e -> dispose());
        
        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnCancelar);
        
        // Agregar paneles al diálogo
        setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void configurarVentana() {
        pack();
        setLocationRelativeTo(getParent());
        setResizable(false);
    }
    
    private String generarCodigoAutomatico() {
        int numero = listaEventos.size() + 1;
        return String.format("EVT-%08d", numero);
    }
    
    private void guardarEvento() {
        // Validar campos
        if (!validarCampos()) {
            return;
        }
        
        try {
            // Crear el evento
            Evento evento = new Evento();
            evento.setCodigo(txtCodigo.getText().trim());
            
            // Parsear fecha
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fecha = LocalDate.parse(txtFecha.getText().trim(), formatter);
            evento.setFecha(fecha);
            
            evento.setTipo((TipoEvento) cmbTipo.getSelectedItem());
            evento.setTitulo(txtTitulo.getText().trim());
            evento.setUbicacion(txtUbicacion.getText().trim());
            evento.setCupoMaximo((Integer) spnCupo.getValue());
            evento.setCostoInscripcion((Double) spnCosto.getValue());
            
            // Agregar a la lista temporal
            listaEventos.add(evento);
            
            JOptionPane.showMessageDialog(this,
                "Evento guardado exitosamente:\n" +
                "Código: " + evento.getCodigo() + "\n" +
                "Título: " + evento.getTitulo(),
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
            
            // Limpiar formulario
            limpiarFormulario();
            
            // Cerrar ventana
            dispose();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al guardar el evento: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private boolean validarCampos() {
        // Validar código
        if (txtCodigo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El código es obligatorio");
            txtCodigo.requestFocus();
            return false;
        }
        
        // Validar fecha
        if (txtFecha.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "La fecha es obligatoria");
            txtFecha.requestFocus();
            return false;
        }
        
        // Validar formato de fecha
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate.parse(txtFecha.getText().trim(), formatter);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Formato de fecha inválido. Use dd/mm/aaaa");
            txtFecha.requestFocus();
            return false;
        }
        
        // Validar título
        if (txtTitulo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El título es obligatorio");
            txtTitulo.requestFocus();
            return false;
        }
        
        // Validar ubicación
        if (txtUbicacion.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "La ubicación es obligatoria");
            txtUbicacion.requestFocus();
            return false;
        }
        
        if (txtUbicacion.getText().trim().length() > 150) {
            JOptionPane.showMessageDialog(this, "La ubicación no puede exceder 150 caracteres");
            txtUbicacion.requestFocus();
            return false;
        }
        
        return true;
    }
    
    private void limpiarFormulario() {
        txtCodigo.setText(generarCodigoAutomatico());
        txtFecha.setText("");
        cmbTipo.setSelectedIndex(0);
        txtTitulo.setText("");
        txtUbicacion.setText("");
        spnCupo.setValue(50);
        spnCosto.setValue(0.0);
    }
    
    // Método estático para obtener la lista de eventos
    public static List<Evento> getListaEventos() {
        return listaEventos;
    }
}
