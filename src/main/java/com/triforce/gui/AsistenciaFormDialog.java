package com.triforce.gui;

import javax.swing.*;
import java.awt.*;
import com.triforce.model.*;
import java.util.ArrayList;
import java.util.List;

public class AsistenciaFormDialog extends JDialog {
    // Lista temporal para guardar asistencias
    private static List<Asistencia> listaAsistencias = new ArrayList<>();
    
    // Componentes del formulario
    private JComboBox<String> cmbActividad;
    private JComboBox<String> cmbParticipante;
    private JTextArea txtInfo;
    private JButton btnRegistrar;
    private JButton btnCancelar;
    
    public AsistenciaFormDialog(JFrame parent) {
        super(parent, "Registrar Asistencia", true);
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
        
        // ===== ACTIVIDAD =====
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(new JLabel("Actividad:"), gbc);
        
        cmbActividad = new JComboBox<>();
        cmbActividad.setPreferredSize(new Dimension(350, 25));
        cmbActividad.addActionListener(e -> actualizarInformacion());
        gbc.gridx = 1;
        mainPanel.add(cmbActividad, gbc);
        
        // ===== PARTICIPANTE =====
        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(new JLabel("Participante:"), gbc);
        
        cmbParticipante = new JComboBox<>();
        cmbParticipante.setPreferredSize(new Dimension(350, 25));
        gbc.gridx = 1;
        mainPanel.add(cmbParticipante, gbc);
        
        // ===== INFORMACIÓN DE LA ACTIVIDAD =====
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.NORTH;
        mainPanel.add(new JLabel("Información:"), gbc);
        
        txtInfo = new JTextArea(4, 30);
        txtInfo.setEditable(false);
        txtInfo.setBackground(new Color(245, 245, 245));
        txtInfo.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollInfo = new JScrollPane(txtInfo);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(scrollInfo, gbc);
        
        // ===== PANEL DE BOTONES =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        btnRegistrar = new JButton("Registrar Asistencia");
        btnRegistrar.setBackground(new Color(76, 175, 80));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.addActionListener(e -> registrarAsistencia());
        
        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(new Color(244, 67, 54));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.addActionListener(e -> dispose());
        
        buttonPanel.add(btnRegistrar);
        buttonPanel.add(btnCancelar);
        
        // Agregar paneles
        setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void cargarDatos() {
        // Cargar actividades
        cmbActividad.removeAllItems();
        List<Actividad> actividades = ActividadFormDialog.getListaActividades();
        
        if (actividades.isEmpty()) {
            cmbActividad.addItem("-- No hay actividades registradas --");
            btnRegistrar.setEnabled(false);
        } else {
            for (Actividad a : actividades) {
                cmbActividad.addItem(a.getCodigo() + " - " + a.getTitulo());
            }
        }
        
        // Cargar participantes inscritos (solo los que tienen inscripciones validadas)
        cargarParticipantesInscritos();
    }
    
    private void cargarParticipantesInscritos() {
        cmbParticipante.removeAllItems();
        
        List<Inscripcion> inscripciones = InscripcionFormDialog.getListaInscripciones();
        List<Participante> participantes = ParticipanteFormDialog.getListaParticipantes();
        
        List<String> participantesValidos = new ArrayList<>();
        
        for (Inscripcion i : inscripciones) {
            if (i.isValidada()) {
                // Buscar el nombre del participante
                for (Participante p : participantes) {
                    if (p.getCorreoElectronico().equals(i.getCorreoParticipante())) {
                        String item = p.getCorreoElectronico() + " - " + p.getNombreCompleto();
                        if (!participantesValidos.contains(item)) {
                            participantesValidos.add(item);
                        }
                        break;
                    }
                }
            }
        }
        
        if (participantesValidos.isEmpty()) {
            cmbParticipante.addItem("-- No hay participantes con inscripciones validadas --");
            btnRegistrar.setEnabled(false);
        } else {
            for (String p : participantesValidos) {
                cmbParticipante.addItem(p);
            }
            if (cmbActividad.getItemCount() > 0 && 
                !cmbActividad.getItemAt(0).startsWith("--")) {
                btnRegistrar.setEnabled(true);
            }
        }
    }
    
    private void actualizarInformacion() {
        String seleccionActividad = (String) cmbActividad.getSelectedItem();
        
        if (seleccionActividad == null || seleccionActividad.startsWith("--")) {
            txtInfo.setText("Seleccione una actividad para ver la información");
            return;
        }
        
        String codigoActividad = seleccionActividad.split(" - ")[0];
        
        // Buscar la actividad
        List<Actividad> actividades = ActividadFormDialog.getListaActividades();
        for (Actividad a : actividades) {
            if (a.getCodigo().equals(codigoActividad)) {
                // Contar asistentes actuales
                int asistentes = 0;
                for (Asistencia asist : listaAsistencias) {
                    if (asist.getCodigoActividad().equals(codigoActividad)) {
                        asistentes++;
                    }
                }
                
                StringBuilder info = new StringBuilder();
                info.append("Título: ").append(a.getTitulo()).append("\n");
                info.append("Tipo: ").append(a.getTipo()).append("\n");
                info.append("Horario: ").append(a.getHoraInicioFormateada())
                    .append(" - ").append(a.getHoraFinFormateada()).append("\n");
                info.append("Cupo: ").append(asistentes).append("/").append(a.getCupoMaximo());
                
                txtInfo.setText(info.toString());
                break;
            }
        }
    }
    
    private void registrarAsistencia() {
        try {
            String seleccionActividad = (String) cmbActividad.getSelectedItem();
            String seleccionParticipante = (String) cmbParticipante.getSelectedItem();
            
            if (seleccionActividad == null || seleccionActividad.startsWith("--")) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar una actividad válida");
                return;
            }
            
            if (seleccionParticipante == null || seleccionParticipante.startsWith("--")) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un participante válido");
                return;
            }
            
            String codigoActividad = seleccionActividad.split(" - ")[0];
            String correoParticipante = seleccionParticipante.split(" - ")[0];
            
            // Verificar si ya está registrado
            for (Asistencia a : listaAsistencias) {
                if (a.getCodigoActividad().equals(codigoActividad) &&
                    a.getCorreoParticipante().equals(correoParticipante)) {
                    JOptionPane.showMessageDialog(this,
                        "Este participante ya tiene registrada su asistencia a esta actividad",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            // Verificar cupo
            List<Actividad> actividades = ActividadFormDialog.getListaActividades();
            Actividad actividadSeleccionada = null;
            for (Actividad a : actividades) {
                if (a.getCodigo().equals(codigoActividad)) {
                    actividadSeleccionada = a;
                    break;
                }
            }
            
            if (actividadSeleccionada != null) {
                int asistentesActuales = 0;
                for (Asistencia a : listaAsistencias) {
                    if (a.getCodigoActividad().equals(codigoActividad)) {
                        asistentesActuales++;
                    }
                }
                
                if (asistentesActuales >= actividadSeleccionada.getCupoMaximo()) {
                    JOptionPane.showMessageDialog(this,
                        "La actividad ha alcanzado su cupo máximo",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            // Registrar asistencia
            Asistencia asistencia = new Asistencia();
            asistencia.setCorreoParticipante(correoParticipante);
            asistencia.setCodigoActividad(codigoActividad);
            
            listaAsistencias.add(asistencia);
            
            JOptionPane.showMessageDialog(this,
                "Asistencia registrada exitosamente\n" +
                "Participante: " + correoParticipante + "\n" +
                "Actividad: " + codigoActividad + "\n" +
                "Fecha/Hora: " + asistencia.getFechaRegistroFormateada(),
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
            
            // Actualizar información
            actualizarInformacion();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al registrar la asistencia: " + e.getMessage(),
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
    public static List<Asistencia> getListaAsistencias() {
        return listaAsistencias;
    }
}
