package com.triforce.gui;

import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import com.triforce.model.*;
import java.util.ArrayList;
import java.util.List;

public class ActividadFormDialog extends JDialog {
    
    private static List<Actividad> listaActividades = new ArrayList<>();
    
    // Componentes del formulario
    private JTextField txtCodigo;
    private JComboBox<String> cmbEvento;
    private JComboBox<TipoActividad> cmbTipo;
    private JTextField txtTitulo;
    private JComboBox<String> cmbEncargado;
    private JTextField txtHoraInicio;
    private JTextField txtHoraFin;
    private JSpinner spnCupo;
    private JButton btnGuardar;
    private JButton btnCancelar;
    
    public ActividadFormDialog(JFrame parent) {
        super(parent, "Nueva Actividad", true);
        initComponents();
        cargarDatos();
        configurarVentana();
    }
    
    private void initComponents() {
        // Panel principal
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // ===== CÓDIGO =====
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(new JLabel("Código:"), gbc);
        
        txtCodigo = new JTextField(20);
        txtCodigo.setText(generarCodigoAutomatico());
        txtCodigo.setToolTipText("Formato: ACT-00000001");
        gbc.gridx = 1;
        mainPanel.add(txtCodigo, gbc);
        
        // ===== EVENTO =====
        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(new JLabel("Evento:"), gbc);
        
        cmbEvento = new JComboBox<>();
        cmbEvento.setPreferredSize(new Dimension(300, 25));
        gbc.gridx = 1;
        mainPanel.add(cmbEvento, gbc);
        
        // ===== TIPO DE ACTIVIDAD =====
        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(new JLabel("Tipo de Actividad:"), gbc);
        
        cmbTipo = new JComboBox<>(TipoActividad.values());
        gbc.gridx = 1;
        mainPanel.add(cmbTipo, gbc);
        
        // ===== TÍTULO =====
        gbc.gridx = 0; gbc.gridy = 3;
        mainPanel.add(new JLabel("Título:"), gbc);
        
        txtTitulo = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(txtTitulo, gbc);
        
        // ===== ENCARGADO =====
        gbc.gridx = 0; gbc.gridy = 4;
        mainPanel.add(new JLabel("Encargado:"), gbc);
        
        cmbEncargado = new JComboBox<>();
        cmbEncargado.setPreferredSize(new Dimension(300, 25));
        gbc.gridx = 1;
        mainPanel.add(cmbEncargado, gbc);
        
        // ===== HORA INICIO =====
        gbc.gridx = 0; gbc.gridy = 5;
        mainPanel.add(new JLabel("Hora Inicio (HH:mm):"), gbc);
        
        txtHoraInicio = new JTextField(20);
        txtHoraInicio.setToolTipText("Formato: 09:00");
        gbc.gridx = 1;
        mainPanel.add(txtHoraInicio, gbc);
        
        // ===== HORA FIN =====
        gbc.gridx = 0; gbc.gridy = 6;
        mainPanel.add(new JLabel("Hora Fin (HH:mm):"), gbc);
        
        txtHoraFin = new JTextField(20);
        txtHoraFin.setToolTipText("Formato: 11:00");
        gbc.gridx = 1;
        mainPanel.add(txtHoraFin, gbc);
        
        // ===== CUPO MÁXIMO =====
        gbc.gridx = 0; gbc.gridy = 7;
        mainPanel.add(new JLabel("Cupo Máximo:"), gbc);
        
        SpinnerNumberModel modelCupo = new SpinnerNumberModel(30, 1, 9999, 1);
        spnCupo = new JSpinner(modelCupo);
        gbc.gridx = 1;
        mainPanel.add(spnCupo, gbc);
        
        // ===== PANEL DE BOTONES =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(new Color(76, 175, 80));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.addActionListener(e -> guardarActividad());
        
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
    
    private void cargarDatos() {
        // Cargar eventos
        cmbEvento.removeAllItems();
        List<Evento> eventos = EventoFormDialog.getListaEventos();
        
        if (eventos.isEmpty()) {
            cmbEvento.addItem("-- No hay eventos registrados --");
            btnGuardar.setEnabled(false);
        } else {
            for (Evento e : eventos) {
                cmbEvento.addItem(e.getCodigo() + " - " + e.getTitulo());
            }
        }
        
        // Cargar participantes como posibles encargados
        cmbEncargado.removeAllItems();
        List<Participante> participantes = ParticipanteFormDialog.getListaParticipantes();
        
        if (participantes.isEmpty()) {
            cmbEncargado.addItem("-- No hay participantes registrados --");
            btnGuardar.setEnabled(false);
        } else {
            for (Participante p : participantes) {
                cmbEncargado.addItem(p.getCorreoElectronico() + " - " + p.getNombreCompleto());
            }
        }
        
        // Habilitar botón solo si hay eventos y participantes
        if (!eventos.isEmpty() && !participantes.isEmpty()) {
            btnGuardar.setEnabled(true);
        }
    }
    
    private String generarCodigoAutomatico() {
        int numero = listaActividades.size() + 1;
        return String.format("ACT-%08d", numero);
    }
    
    private void guardarActividad() {
        if (!validarCampos()) {
            return;
        }
        
        try {
            // Extraer código del evento
            String seleccionEvento = (String) cmbEvento.getSelectedItem();
            String codigoEvento = seleccionEvento.split(" - ")[0];
            
            // Extraer correo del encargado
            String seleccionEncargado = (String) cmbEncargado.getSelectedItem();
            String correoEncargado = seleccionEncargado.split(" - ")[0];
            
            // Parsear horas
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
            LocalTime horaInicio = LocalTime.parse(txtHoraInicio.getText().trim(), formatter);
            LocalTime horaFin = LocalTime.parse(txtHoraFin.getText().trim(), formatter);
            
            // Validar que hora fin sea después de hora inicio
            if (horaFin.isBefore(horaInicio) || horaFin.equals(horaInicio)) {
                JOptionPane.showMessageDialog(this, "La hora de fin debe ser posterior a la hora de inicio");
                txtHoraFin.requestFocus();
                return;
            }
            
            // Crear la actividad
            Actividad actividad = new Actividad();
            actividad.setCodigo(txtCodigo.getText().trim());
            actividad.setCodigoEvento(codigoEvento);
            actividad.setTipo((TipoActividad) cmbTipo.getSelectedItem());
            actividad.setTitulo(txtTitulo.getText().trim());
            actividad.setCorreoEncargado(correoEncargado);
            actividad.setHoraInicio(horaInicio);
            actividad.setHoraFin(horaFin);
            actividad.setCupoMaximo((Integer) spnCupo.getValue());
            
            // Agregar a la lista
            listaActividades.add(actividad);
            
            JOptionPane.showMessageDialog(this,
                "Actividad guardada exitosamente:\n" +
                "Código: " + actividad.getCodigo() + "\n" +
                "Título: " + actividad.getTitulo() + "\n" +
                "Horario: " + actividad.getHoraInicioFormateada() + " - " + actividad.getHoraFinFormateada(),
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
            
            // Limpiar formulario
            limpiarFormulario();
            dispose();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al guardar la actividad: " + e.getMessage(),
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
        
        // Validar evento seleccionado
        String seleccionEvento = (String) cmbEvento.getSelectedItem();
        if (seleccionEvento == null || seleccionEvento.startsWith("--")) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un evento válido");
            return false;
        }
        
        // Validar título
        if (txtTitulo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El título es obligatorio");
            txtTitulo.requestFocus();
            return false;
        }
        
        // Validar encargado
        String seleccionEncargado = (String) cmbEncargado.getSelectedItem();
        if (seleccionEncargado == null || seleccionEncargado.startsWith("--")) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un encargado válido");
            return false;
        }
        
        // Validar formato de horas
        if (txtHoraInicio.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "La hora de inicio es obligatoria");
            txtHoraInicio.requestFocus();
            return false;
        }
        
        if (txtHoraFin.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "La hora de fin es obligatoria");
            txtHoraFin.requestFocus();
            return false;
        }
        
        // Validar formato de hora
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
            LocalTime.parse(txtHoraInicio.getText().trim(), formatter);
            LocalTime.parse(txtHoraFin.getText().trim(), formatter);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Formato de hora inválido. Use HH:mm (ejemplo: 09:30)");
            return false;
        }
        
        return true;
    }
    
    private void limpiarFormulario() {
        txtCodigo.setText(generarCodigoAutomatico());
        cmbEvento.setSelectedIndex(0);
        cmbTipo.setSelectedIndex(0);
        txtTitulo.setText("");
        cmbEncargado.setSelectedIndex(0);
        txtHoraInicio.setText("");
        txtHoraFin.setText("");
        spnCupo.setValue(30);
    }
    
    private void configurarVentana() {
        pack();
        setLocationRelativeTo(getParent());
        setResizable(false);
    }
    
    // Método estático para obtener la lista
    public static List<Actividad> getListaActividades() {
        return listaActividades;
    }
}
