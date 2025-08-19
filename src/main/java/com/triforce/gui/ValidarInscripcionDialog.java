package com.triforce.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import com.triforce.model.*;
import java.util.List;

public class ValidarInscripcionDialog extends JDialog {
    private JTable tablaInscripciones;
    private DefaultTableModel modeloTabla;
    private JButton btnValidar;
    private JButton btnCerrar;
    
    public ValidarInscripcionDialog(JFrame parent) {
        super(parent, "Validar Inscripciones", true);
        initComponents();
        cargarDatos();
        configurarVentana();
    }
    
    private void initComponents() {
        // Crear modelo de tabla
        String[] columnas = {"Participante", "Evento", "Tipo", "Estado", "Pago"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        // Crear tabla
        tablaInscripciones = new JTable(modeloTabla);
        tablaInscripciones.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Ajustar ancho de columnas
        tablaInscripciones.getColumnModel().getColumn(0).setPreferredWidth(200);
        tablaInscripciones.getColumnModel().getColumn(1).setPreferredWidth(150);
        tablaInscripciones.getColumnModel().getColumn(2).setPreferredWidth(100);
        tablaInscripciones.getColumnModel().getColumn(3).setPreferredWidth(100);
        tablaInscripciones.getColumnModel().getColumn(4).setPreferredWidth(100);
        
        JScrollPane scrollPane = new JScrollPane(tablaInscripciones);
        scrollPane.setPreferredSize(new Dimension(750, 400));
        
        // Panel de botones
        JPanel buttonPanel = new JPanel();
        
        btnValidar = new JButton("Validar Inscripción");
        btnValidar.setBackground(new Color(76, 175, 80));
        btnValidar.setForeground(Color.WHITE);
        btnValidar.setFocusPainted(false);
        btnValidar.addActionListener(e -> validarInscripcionSeleccionada());
        
        btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());
        
        JButton btnRefrescar = new JButton("Refrescar");
        btnRefrescar.addActionListener(e -> cargarDatos());
        
        buttonPanel.add(btnValidar);
        buttonPanel.add(btnRefrescar);
        buttonPanel.add(btnCerrar);
        
        // Agregar componentes
        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void cargarDatos() {
        modeloTabla.setRowCount(0);
        
        List<Inscripcion> inscripciones = InscripcionFormDialog.getListaInscripciones();
        List<Participante> participantes = ParticipanteFormDialog.getListaParticipantes();
        List<Evento> eventos = EventoFormDialog.getListaEventos();
        List<Pago> pagos = PagoFormDialog.getListaPagos();
        
        for (Inscripcion inscripcion : inscripciones) {
            // Buscar nombre del participante
            String nombreParticipante = "Desconocido";
            for (Participante p : participantes) {
                if (p.getCorreoElectronico().equals(inscripcion.getCorreoParticipante())) {
                    nombreParticipante = p.getNombreCompleto();
                    break;
                }
            }
            
            // Buscar título del evento
            String tituloEvento = "Desconocido";
            for (Evento e : eventos) {
                if (e.getCodigo().equals(inscripcion.getCodigoEvento())) {
                    tituloEvento = e.getTitulo();
                    break;
                }
            }
            
            // Verificar si tiene pago
            boolean tienePago = false;
            for (Pago p : pagos) {
                if (p.getCorreoParticipante().equals(inscripcion.getCorreoParticipante()) &&
                    p.getCodigoEvento().equals(inscripcion.getCodigoEvento())) {
                    tienePago = true;
                    break;
                }
            }
            
            Object[] fila = {
                nombreParticipante,
                tituloEvento,
                inscripcion.getTipo(),
                inscripcion.isValidada() ? "VALIDADA" : "PENDIENTE",
                tienePago ? "SÍ" : "NO"
            };
            
            modeloTabla.addRow(fila);
        }
        
        if (inscripciones.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No hay inscripciones registradas",
                "Información",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void validarInscripcionSeleccionada() {
        int filaSeleccionada = tablaInscripciones.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                "Debe seleccionar una inscripción",
                "Advertencia",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String estado = (String) modeloTabla.getValueAt(filaSeleccionada, 3);
        if ("VALIDADA".equals(estado)) {
            JOptionPane.showMessageDialog(this,
                "Esta inscripción ya está validada",
                "Información",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        String tienePago = (String) modeloTabla.getValueAt(filaSeleccionada, 4);
        if ("NO".equals(tienePago)) {
            int respuesta = JOptionPane.showConfirmDialog(this,
                "Esta inscripción no tiene pago registrado.\n¿Desea validarla de todas formas?",
                "Confirmar validación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
            
            if (respuesta != JOptionPane.YES_OPTION) {
                return;
            }
        }
        
        // Buscar y validar la inscripción
        String nombreParticipante = (String) modeloTabla.getValueAt(filaSeleccionada, 0);
        String tituloEvento = (String) modeloTabla.getValueAt(filaSeleccionada, 1);
        
        List<Inscripcion> inscripciones = InscripcionFormDialog.getListaInscripciones();
        List<Participante> participantes = ParticipanteFormDialog.getListaParticipantes();
        List<Evento> eventos = EventoFormDialog.getListaEventos();
        
        // Encontrar correo del participante
        String correoParticipante = null;
        for (Participante p : participantes) {
            if (p.getNombreCompleto().equals(nombreParticipante)) {
                correoParticipante = p.getCorreoElectronico();
                break;
            }
        }
        
        // Encontrar código del evento
        String codigoEvento = null;
        for (Evento e : eventos) {
            if (e.getTitulo().equals(tituloEvento)) {
                codigoEvento = e.getCodigo();
                break;
            }
        }
        
        // Validar la inscripción
        for (Inscripcion i : inscripciones) {
            if (i.getCorreoParticipante().equals(correoParticipante) &&
                i.getCodigoEvento().equals(codigoEvento)) {
                i.setValidada(true);
                
                JOptionPane.showMessageDialog(this,
                    "Inscripción validada exitosamente:\n" +
                    "Participante: " + nombreParticipante + "\n" +
                    "Evento: " + tituloEvento,
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
                
                cargarDatos(); // Refrescar tabla
                return;
            }
        }
    }
    
    private void configurarVentana() {
        pack();
        setLocationRelativeTo(getParent());
        setResizable(false);
    }
}
