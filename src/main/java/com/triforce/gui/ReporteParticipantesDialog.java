package com.triforce.gui;

import com.triforce.reports.ReportGenerator;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class ReporteParticipantesDialog extends JDialog {
    private JEditorPane editorPane;
    private JButton btnGenerar;
    private JButton btnGuardar;
    private JButton btnCerrar;
    
    public ReporteParticipantesDialog(JFrame parent) {
        super(parent, "Reporte de Participantes", true);
        initComponents();
        configurarVentana();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        
        // Panel superior con botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        
        btnGenerar = new JButton("🔄 Generar Reporte");
        btnGenerar.setBackground(new Color(155, 89, 182));
        btnGenerar.setForeground(Color.WHITE);
        btnGenerar.setFocusPainted(false);
        btnGenerar.addActionListener(this::generarReporte);
        
        btnGuardar = new JButton("💾 Guardar HTML");
        btnGuardar.setBackground(new Color(46, 204, 113));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setEnabled(false);
        btnGuardar.addActionListener(this::guardarReporte);
        
        btnCerrar = new JButton("❌ Cerrar");
        btnCerrar.addActionListener(e -> dispose());
        
        panelBotones.add(btnGenerar);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCerrar);
        
        // Editor para mostrar el HTML
        editorPane = new JEditorPane();
        editorPane.setContentType("text/html");
        editorPane.setEditable(false);
        editorPane.setText("<html><body><h2>Presiona 'Generar Reporte' para crear el reporte de participantes</h2></body></html>");
        
        JScrollPane scrollPane = new JScrollPane(editorPane);
        scrollPane.setPreferredSize(new Dimension(800, 600));
        
        add(panelBotones, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private void generarReporte(ActionEvent e) {
        try {
            String htmlContent = ReportGenerator.generarReporteParticipantes();
            editorPane.setText(htmlContent);
            btnGuardar.setEnabled(true);
            
            JOptionPane.showMessageDialog(this,
                "Reporte de participantes generado exitosamente",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error al generar el reporte: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void guardarReporte(ActionEvent e) {
        try {
            String contenido = editorPane.getText();
            String nombreArchivo = "reporte_participantes_" + 
                System.currentTimeMillis() + ".html";
            
            ReportGenerator.guardarReporte(contenido, nombreArchivo);
            
            JOptionPane.showMessageDialog(this,
                "Reporte guardado como: " + nombreArchivo + "\n" +
                "Ubicación: ./output/" + nombreArchivo,
                "Archivo Guardado",
                JOptionPane.INFORMATION_MESSAGE);
                
            // Preguntar si quiere abrir el archivo
            int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Desea abrir el archivo generado?",
                "Abrir Archivo",
                JOptionPane.YES_NO_OPTION);
                
            if (respuesta == JOptionPane.YES_OPTION) {
                Desktop.getDesktop().open(new File("output/" + nombreArchivo));
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error al guardar el reporte: " + ex.getMessage(),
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
