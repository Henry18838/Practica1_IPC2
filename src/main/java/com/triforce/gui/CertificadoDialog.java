package com.triforce.gui;

import com.triforce.model.*;
import com.triforce.reports.ReportGenerator;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.List;

public class CertificadoDialog extends JDialog {
    private JComboBox<String> cmbParticipante;
    private JComboBox<String> cmbEvento;
    private JEditorPane editorPane;
    private JButton btnGenerar;
    private JButton btnGuardar;
    private JButton btnCerrar;
    
    public CertificadoDialog(JFrame parent) {
        super(parent, "Generar Certificado", true);
        initComponents();
        cargarDatos();
        configurarVentana();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        
        // Panel superior - Selección
        JPanel panelSeleccion = new JPanel(new GridBagLayout());
        panelSeleccion.setBorder(BorderFactory.createTitledBorder("Seleccionar Participante y Evento"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0;
        panelSeleccion.add(new JLabel("Participante:"), gbc);
        
        cmbParticipante = new JComboBox<>();
        cmbParticipante.setPreferredSize(new Dimension(300, 25));
        gbc.gridx = 1;
        panelSeleccion.add(cmbParticipante, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panelSeleccion.add(new JLabel("Evento:"), gbc);
        
        cmbEvento = new JComboBox<>();
        cmbEvento.setPreferredSize(new Dimension(300, 25));
        gbc.gridx = 1;
        panelSeleccion.add(cmbEvento, gbc);
        
        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        
        btnGenerar = new JButton("🏆 Generar Certificado");
        btnGenerar.setBackground(new Color(241, 196, 15));
        btnGenerar.setForeground(Color.WHITE);
        btnGenerar.setFocusPainted(false);
        btnGenerar.addActionListener(this::generarCertificado);
        
        btnGuardar = new JButton("💾 Guardar HTML");
        btnGuardar.setBackground(new Color(46, 204, 113));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setEnabled(false);
        btnGuardar.addActionListener(this::guardarCertificado);
        
        btnCerrar = new JButton("❌ Cerrar");
        btnCerrar.addActionListener(e -> dispose());
        
        panelBotones.add(btnGenerar);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCerrar);
        
        // Combinar paneles superiores
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.add(panelSeleccion, BorderLayout.CENTER);
        panelSuperior.add(panelBotones, BorderLayout.SOUTH);
        
        // Editor para mostrar el certificado
        editorPane = new JEditorPane();
        editorPane.setContentType("text/html");
        editorPane.setEditable(false);
        editorPane.setText("<html><body><h2>Selecciona un participante y evento para generar el certificado</h2></body></html>");
        
        JScrollPane scrollPane = new JScrollPane(editorPane);
        scrollPane.setPreferredSize(new Dimension(800, 500));
        
        add(panelSuperior, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private void cargarDatos() {
        // Cargar participantes con inscripciones validadas
        cmbParticipante.removeAllItems();
        List<Participante> participantes = ParticipanteFormDialog.getListaParticipantes();
        List<Inscripcion> inscripciones = InscripcionFormDialog.getListaInscripciones();
        
        for (Participante p : participantes) {
            // Verificar si tiene al menos una inscripción validada
            boolean tieneInscripcionValidada = false;
            for (Inscripcion i : inscripciones) {
                if (i.getCorreoParticipante().equals(p.getCorreoElectronico()) && i.isValidada()) {
                    tieneInscripcionValidada = true;
                    break;
                }
            }
            
            if (tieneInscripcionValidada) {
                cmbParticipante.addItem(p.getCorreoElectronico() + " - " + p.getNombreCompleto());
            }
        }
        
        if (cmbParticipante.getItemCount() == 0) {
            cmbParticipante.addItem("-- No hay participantes con inscripciones validadas --");
            btnGenerar.setEnabled(false);
        }
        
        // Cargar eventos
        cmbEvento.removeAllItems();
        List<Evento> eventos = EventoFormDialog.getListaEventos();
        
        for (Evento e : eventos) {
            cmbEvento.addItem(e.getCodigo() + " - " + e.getTitulo());
        }
        
        if (cmbEvento.getItemCount() == 0) {
            cmbEvento.addItem("-- No hay eventos registrados --");
            btnGenerar.setEnabled(false);
        }
    }
    
    private void generarCertificado(ActionEvent e) {
        try {
            String seleccionParticipante = (String) cmbParticipante.getSelectedItem();
            String seleccionEvento = (String) cmbEvento.getSelectedItem();
            
            if (seleccionParticipante == null || seleccionParticipante.startsWith("--")) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un participante válido");
                return;
            }
            
            if (seleccionEvento == null || seleccionEvento.startsWith("--")) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un evento válido");
                return;
            }
            
            String correoParticipante = seleccionParticipante.split(" - ")[0];
            String codigoEvento = seleccionEvento.split(" - ")[0];
            
            String htmlContent = ReportGenerator.generarCertificado(correoParticipante, codigoEvento);
            editorPane.setText(htmlContent);
            btnGuardar.setEnabled(true);
            
            JOptionPane.showMessageDialog(this,
                "Certificado generado exitosamente",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error al generar el certificado: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void guardarCertificado(ActionEvent e) {
        try {
            String contenido = editorPane.getText();
            
            if (contenido.contains("❌")) {
                JOptionPane.showMessageDialog(this,
                    "No se puede guardar un certificado con errores",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String seleccionParticipante = (String) cmbParticipante.getSelectedItem();
            String seleccionEvento = (String) cmbEvento.getSelectedItem();
            
            String correoParticipante = seleccionParticipante.split(" - ")[0];
            String codigoEvento = seleccionEvento.split(" - ")[0];
            
            String nombreArchivo = "certificado_" + correoParticipante.replace("@", "_") + 
                                  "_" + codigoEvento + "_" + System.currentTimeMillis() + ".html";
            
            ReportGenerator.guardarReporte(contenido, nombreArchivo);
            
            JOptionPane.showMessageDialog(this,
                "Certificado guardado como: " + nombreArchivo + "\n" +
                "Ubicación: ./output/" + nombreArchivo,
                "Archivo Guardado",
                JOptionPane.INFORMATION_MESSAGE);
                
            // Preguntar si quiere abrir el archivo
            int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Desea abrir el certificado generado?",
                "Abrir Certificado",
                JOptionPane.YES_NO_OPTION);
                
            if (respuesta == JOptionPane.YES_OPTION) {
                Desktop.getDesktop().open(new File("output/" + nombreArchivo));
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error al guardar el certificado: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void configurarVentana() {
        pack();
        setLocationRelativeTo(getParent());
        setResizable(true);
    }
}
