package com.triforce.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import com.triforce.model.Participante;
import java.util.List;

public class ListaParticipantesDialog extends JDialog {
    private JTable tablaParticipantes;
    private DefaultTableModel modeloTabla;
    
    public ListaParticipantesDialog(JFrame parent) {
        super(parent, "Lista de Participantes", true);
        initComponents();
        cargarDatos();
        configurarVentana();
    }
    
    private void initComponents() {
        // Crear modelo de tabla
        String[] columnas = {"Nombre Completo", "Tipo", "Institución", "Correo Electrónico"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        // Crear tabla
        tablaParticipantes = new JTable(modeloTabla);
        tablaParticipantes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaParticipantes.getTableHeader().setReorderingAllowed(false);
        
        // Ajustar ancho de columnas
        tablaParticipantes.getColumnModel().getColumn(0).setPreferredWidth(200);
        tablaParticipantes.getColumnModel().getColumn(1).setPreferredWidth(100);
        tablaParticipantes.getColumnModel().getColumn(2).setPreferredWidth(200);
        tablaParticipantes.getColumnModel().getColumn(3).setPreferredWidth(200);
        
        // Scroll para la tabla
        JScrollPane scrollPane = new JScrollPane(tablaParticipantes);
        scrollPane.setPreferredSize(new Dimension(700, 400));
        
        // Panel de botones
        JPanel buttonPanel = new JPanel();
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());
        
        JButton btnRefrescar = new JButton("Refrescar");
        btnRefrescar.addActionListener(e -> cargarDatos());
        
        buttonPanel.add(btnRefrescar);
        buttonPanel.add(btnCerrar);
        
        // Agregar componentes
        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void cargarDatos() {
        // Limpiar tabla
        modeloTabla.setRowCount(0);
        
        // Obtener lista de participantes
        List<Participante> participantes = ParticipanteFormDialog.getListaParticipantes();
        
        // Agregar cada participante a la tabla
        for (Participante participante : participantes) {
            Object[] fila = {
                participante.getNombreCompleto(),
                participante.getTipo(),
                participante.getInstitucion(),
                participante.getCorreoElectronico()
            };
            modeloTabla.addRow(fila);
        }
        
        // Mostrar mensaje si no hay participantes
        if (participantes.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No hay participantes registrados",
                "Información",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void configurarVentana() {
        pack();
        setLocationRelativeTo(getParent());
        setResizable(false);
    }
}
