package com.triforce.gui;

import javax.swing.*;
import java.awt.*;
import com.triforce.model.*;
import java.util.ArrayList;
import java.util.List;

public class InscripcionFormDialog extends JDialog {
    // Lista temporal para guardar inscripciones
    private static List<Inscripcion> listaInscripciones = new ArrayList<>();
    
    // Componentes del formulario
    private JComboBox<String> cmbParticipante;
    private JComboBox<String> cmbEvento;
    private JComboBox<TipoInscripcion> cmbTipoInscripcion;
    private JButton btnGuardar;
    private JButton btnCancelar;
    
    public InscripcionFormDialog(JFrame parent) {
        super(parent, "Nueva Inscripción", true);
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
        
        // ===== PARTICIPANTE =====
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(new JLabel("Participante:"), gbc);
        
        cmbParticipante = new JComboBox<>();
        cmbParticipante.setPreferredSize(new Dimension(300, 25));
        gbc.gridx = 1;
        mainPanel.add(cmbParticipante, gbc);
        
        // ===== EVENTO =====
        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(new JLabel("Evento:"), gbc);
        
        cmbEvento = new JComboBox<>();
        cmbEvento.setPreferredSize(new Dimension(300, 25));
        gbc.gridx = 1;
        mainPanel.add(cmbEvento, gbc);
        
        // ===== TIPO DE INSCRIPCIÓN =====
        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(new JLabel("Tipo de Inscripción:"), gbc);
        
        cmbTipoInscripcion = new JComboBox<>(TipoInscripcion.values());
        gbc.gridx = 1;
        mainPanel.add(cmbTipoInscripcion, gbc);
        
        // ===== NOTA INFORMATIVA =====
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        JLabel lblNota = new JLabel("<html><i>Nota: La inscripción quedará pendiente hasta registrar el pago</i></html>");
        lblNota.setForeground(Color.BLUE);
        mainPanel.add(lblNota, gbc);
        
        // ===== PANEL DE BOTONES =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(new Color(76, 175, 80));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.addActionListener(e -> guardarInscripcion());
        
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
        // Cargar participantes
        cmbParticipante.removeAllItems();
        List<Participante> participantes = ParticipanteFormDialog.getListaParticipantes();
        
        if (participantes.isEmpty()) {
            cmbParticipante.addItem("-- No hay participantes registrados --");
            btnGuardar.setEnabled(false);
        } else {
            for (Participante p : participantes) {
                cmbParticipante.addItem(p.getCorreoElectronico() + " - " + p.getNombreCompleto());
            }
        }
        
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
        
        // Si hay datos, habilitar el botón
        if (!participantes.isEmpty() && !eventos.isEmpty()) {
            btnGuardar.setEnabled(true);
        }
    }
    
    private void guardarInscripcion() {
        try {
            // Obtener correo del participante
            String seleccionParticipante = (String) cmbParticipante.getSelectedItem();
            if (seleccionParticipante == null || seleccionParticipante.startsWith("--")) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un participante válido");
                return;
            }
            String correo = seleccionParticipante.split(" - ")[0];
            
            // Obtener código del evento
            String seleccionEvento = (String) cmbEvento.getSelectedItem();
            if (seleccionEvento == null || seleccionEvento.startsWith("--")) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un evento válido");
                return;
            }
            String codigoEvento = seleccionEvento.split(" - ")[0];
            
            // Verificar si ya existe la inscripción
            for (Inscripcion i : listaInscripciones) {
                if (i.getCorreoParticipante().equals(correo) && 
                    i.getCodigoEvento().equals(codigoEvento)) {
                    JOptionPane.showMessageDialog(this,
                        "Este participante ya está inscrito en este evento",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            // Verificar cupo del evento
            int inscritosEnEvento = 0;
            for (Inscripcion i : listaInscripciones) {
                if (i.getCodigoEvento().equals(codigoEvento)) {
                    inscritosEnEvento++;
                }
            }
            
            // Buscar el evento para verificar cupo
            List<Evento> eventos = EventoFormDialog.getListaEventos();
            Evento eventoSeleccionado = null;
            for (Evento e : eventos) {
                if (e.getCodigo().equals(codigoEvento)) {
                    eventoSeleccionado = e;
                    break;
                }
            }
            
            if (eventoSeleccionado != null && inscritosEnEvento >= eventoSeleccionado.getCupoMaximo()) {
                JOptionPane.showMessageDialog(this,
                    "El evento ha alcanzado su cupo máximo",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Crear la inscripción
            Inscripcion inscripcion = new Inscripcion();
            inscripcion.setCorreoParticipante(correo);
            inscripcion.setCodigoEvento(codigoEvento);
            inscripcion.setTipo((TipoInscripcion) cmbTipoInscripcion.getSelectedItem());
            inscripcion.setValidada(false); // Por defecto no validada
            
            // Agregar a la lista
            listaInscripciones.add(inscripcion);
            
            JOptionPane.showMessageDialog(this,
                "Inscripción registrada exitosamente\n" +
                "Estado: PENDIENTE DE PAGO\n" +
                "Participante: " + correo + "\n" +
                "Evento: " + codigoEvento,
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
            
            dispose();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al guardar la inscripción: " + e.getMessage(),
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
    public static List<Inscripcion> getListaInscripciones() {
        return listaInscripciones;
    }
}
