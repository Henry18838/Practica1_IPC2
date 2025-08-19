package com.triforce.gui;

import javax.swing.*;
import java.awt.*;
import com.triforce.model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class ParticipanteFormDialog extends JDialog {
    // Lista temporal para guardar participantes
    private static List<Participante> listaParticipantes = new ArrayList<>();
    
    // Componentes del formulario
    private JTextField txtNombre;
    private JComboBox<TipoParticipante> cmbTipo;
    private JTextField txtInstitucion;
    private JTextField txtCorreo;
    private JButton btnGuardar;
    private JButton btnCancelar;
    
    public ParticipanteFormDialog(JFrame parent) {
        super(parent, "Registro de Participante", true);
        initComponents();
        configurarVentana();
    }
    
    private void initComponents() {
        // Panel principal
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // ===== NOMBRE COMPLETO =====
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(new JLabel("Nombre Completo:"), gbc);
        
        txtNombre = new JTextField(25);
        txtNombre.setToolTipText("Máximo 45 caracteres");
        gbc.gridx = 1;
        mainPanel.add(txtNombre, gbc);
        
        // ===== TIPO DE PARTICIPANTE =====
        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(new JLabel("Tipo:"), gbc);
        
        cmbTipo = new JComboBox<>(TipoParticipante.values());
        gbc.gridx = 1;
        mainPanel.add(cmbTipo, gbc);
        
        // ===== INSTITUCIÓN =====
        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(new JLabel("Institución:"), gbc);
        
        txtInstitucion = new JTextField(25);
        txtInstitucion.setToolTipText("Máximo 150 caracteres");
        gbc.gridx = 1;
        mainPanel.add(txtInstitucion, gbc);
        
        // ===== CORREO ELECTRÓNICO =====
        gbc.gridx = 0; gbc.gridy = 3;
        mainPanel.add(new JLabel("Correo Electrónico:"), gbc);
        
        txtCorreo = new JTextField(25);
        txtCorreo.setToolTipText("ejemplo@correo.com");
        gbc.gridx = 1;
        mainPanel.add(txtCorreo, gbc);
        
        // ===== PANEL DE BOTONES =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(new Color(76, 175, 80));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.addActionListener(e -> guardarParticipante());
        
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
    
    private void configurarVentana() {
        pack();
        setLocationRelativeTo(getParent());
        setResizable(false);
    }
    
    private void guardarParticipante() {
        // Validar campos
        if (!validarCampos()) {
            return;
        }
        
        try {
            // Verificar si el correo ya existe
            String correo = txtCorreo.getText().trim().toLowerCase();
            for (Participante p : listaParticipantes) {
                if (p.getCorreoElectronico().equalsIgnoreCase(correo)) {
                    JOptionPane.showMessageDialog(this,
                        "Ya existe un participante con ese correo electrónico",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    txtCorreo.requestFocus();
                    return;
                }
            }
            
            // Crear el participante
            Participante participante = new Participante();
            participante.setNombreCompleto(txtNombre.getText().trim());
            participante.setTipo((TipoParticipante) cmbTipo.getSelectedItem());
            participante.setInstitucion(txtInstitucion.getText().trim());
            participante.setCorreoElectronico(correo);
            
            // Agregar a la lista
            listaParticipantes.add(participante);
            
            JOptionPane.showMessageDialog(this,
                "Participante guardado exitosamente:\n" +
                "Nombre: " + participante.getNombreCompleto() + "\n" +
                "Correo: " + participante.getCorreoElectronico(),
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
            
            // Limpiar formulario
            limpiarFormulario();
            
            // Cerrar ventana
            dispose();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al guardar el participante: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private boolean validarCampos() {
        // Validar nombre
        if (txtNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre es obligatorio");
            txtNombre.requestFocus();
            return false;
        }
        
        if (txtNombre.getText().trim().length() > 45) {
            JOptionPane.showMessageDialog(this, "El nombre no puede exceder 45 caracteres");
            txtNombre.requestFocus();
            return false;
        }
        
        // Validar institución
        if (txtInstitucion.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "La institución es obligatoria");
            txtInstitucion.requestFocus();
            return false;
        }
        
        if (txtInstitucion.getText().trim().length() > 150) {
            JOptionPane.showMessageDialog(this, "La institución no puede exceder 150 caracteres");
            txtInstitucion.requestFocus();
            return false;
        }
        
        // Validar correo
        if (txtCorreo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El correo es obligatorio");
            txtCorreo.requestFocus();
            return false;
        }
        
        // Validar formato de correo
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        Pattern pattern = Pattern.compile(emailRegex);
        if (!pattern.matcher(txtCorreo.getText().trim()).matches()) {
            JOptionPane.showMessageDialog(this, "El formato del correo no es válido");
            txtCorreo.requestFocus();
            return false;
        }
        
        return true;
    }
    
    private void limpiarFormulario() {
        txtNombre.setText("");
        cmbTipo.setSelectedIndex(0);
        txtInstitucion.setText("");
        txtCorreo.setText("");
    }
    
    // Método estático para obtener la lista
    public static List<Participante> getListaParticipantes() {
        return listaParticipantes;
    }
}
