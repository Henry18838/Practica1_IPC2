package com.triforce.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import com.triforce.model.Evento;
import java.util.List;

public class ListaEventosDialog extends JDialog {
    private JTable tablaEventos;
    private DefaultTableModel modeloTabla;
    
    public ListaEventosDialog(JFrame parent) {
        super(parent, "Lista de Eventos", true);
        initComponents();
        cargarDatos();
        configurarVentana();
    }
    
    private void initComponents() {
        // Crear modelo de tabla
        String[] columnas = {"Código", "Fecha", "Tipo", "Título", "Ubicación", "Cupo", "Costo"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // No editable
            }
        };
        
        // Crear tabla
        tablaEventos = new JTable(modeloTabla);
        tablaEventos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaEventos.getTableHeader().setReorderingAllowed(false);
        
        // Scroll para la tabla
        JScrollPane scrollPane = new JScrollPane(tablaEventos);
        scrollPane.setPreferredSize(new Dimension(800, 400));
        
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
        
        // Obtener lista de eventos
        List<Evento> eventos = EventoFormDialog.getListaEventos();
        
        // Agregar cada evento a la tabla
        for (Evento evento : eventos) {
            Object[] fila = {
                evento.getCodigo(),
                evento.getFechaFormateada(),
                evento.getTipo(),
                evento.getTitulo(),
                evento.getUbicacion(),
                evento.getCupoMaximo(),
                String.format("Q%.2f", evento.getCostoInscripcion())
            };
            modeloTabla.addRow(fila);
        }
        
        // Mostrar mensaje si no hay eventos
        if (eventos.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No hay eventos registrados",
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
