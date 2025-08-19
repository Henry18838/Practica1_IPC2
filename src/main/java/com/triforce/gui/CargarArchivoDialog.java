package com.triforce.gui;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import com.triforce.processor.FileProcessor;

public class CargarArchivoDialog extends JDialog {
    private JTextField txtRutaArchivo;
    private JButton btnSeleccionar;
    private JButton btnProcesar;
    private JButton btnCancelar;
    private JTextArea txtLog;
    private JProgressBar progressBar;
    private JLabel lblEstado;
    
    private FileProcessor processor;
    
    public CargarArchivoDialog(JFrame parent) {
        super(parent, "Cargar y Procesar Archivo", true);
        this.processor = new FileProcessor();
        initComponents();
        configurarVentana();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        
        // Panel superior - Selección de archivo
        JPanel panelArchivo = new JPanel(new GridBagLayout());
        panelArchivo.setBorder(BorderFactory.createTitledBorder("Seleccionar Archivo"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        gbc.gridx = 0; gbc.gridy = 0;
        panelArchivo.add(new JLabel("Archivo:"), gbc);
        
        txtRutaArchivo = new JTextField(30);
        txtRutaArchivo.setEditable(false);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        panelArchivo.add(txtRutaArchivo, gbc);
        
        btnSeleccionar = new JButton("Seleccionar...");
        btnSeleccionar.addActionListener(this::seleccionarArchivo);
        gbc.gridx = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        panelArchivo.add(btnSeleccionar, gbc);
        
        // Panel central - Log de procesamiento
        JPanel panelLog = new JPanel(new BorderLayout());
        panelLog.setBorder(BorderFactory.createTitledBorder("Log de Procesamiento"));
        
        txtLog = new JTextArea(15, 60);
        txtLog.setEditable(false);
        txtLog.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtLog.setBackground(new Color(248, 248, 248));
        JScrollPane scrollLog = new JScrollPane(txtLog);
        panelLog.add(scrollLog, BorderLayout.CENTER);
        
        // Panel de progreso
        JPanel panelProgreso = new JPanel(new BorderLayout());
        progressBar = new JProgressBar();
        progressBar.setStringPainted(true);
        progressBar.setString("Listo para procesar");
        
        lblEstado = new JLabel("Seleccione un archivo para comenzar");
        lblEstado.setHorizontalAlignment(SwingConstants.CENTER);
        
        panelProgreso.add(progressBar, BorderLayout.CENTER);
        panelProgreso.add(lblEstado, BorderLayout.SOUTH);
        
        panelLog.add(panelProgreso, BorderLayout.SOUTH);
        
        // Panel inferior - Botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        
        btnProcesar = new JButton("Procesar Archivo");
        btnProcesar.setBackground(new Color(76, 175, 80));
        btnProcesar.setForeground(Color.WHITE);
        btnProcesar.setFocusPainted(false);
        btnProcesar.setEnabled(false);
        btnProcesar.addActionListener(this::procesarArchivo);
        
        btnCancelar = new JButton("Cerrar");
        btnCancelar.addActionListener(e -> dispose());
        
        panelBotones.add(btnProcesar);
        panelBotones.add(btnCancelar);
        
        // Agregar paneles
        add(panelArchivo, BorderLayout.NORTH);
        add(panelLog, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
    
    private void seleccionarArchivo(ActionEvent e) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Seleccionar archivo de comandos");
        
        // Filtros de archivo
        FileNameExtensionFilter filtroTxt = new FileNameExtensionFilter("Archivos de texto (*.txt)", "txt");
        FileNameExtensionFilter filtroTodos = new FileNameExtensionFilter("Todos los archivos (*.*)", "*");
        
        fileChooser.addChoosableFileFilter(filtroTxt);
        fileChooser.addChoosableFileFilter(filtroTodos);
        fileChooser.setFileFilter(filtroTxt);
        
        // Directorio inicial
        fileChooser.setCurrentDirectory(new File(System.getProperty("user.home")));
        
        int resultado = fileChooser.showOpenDialog(this);
        
        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivoSeleccionado = fileChooser.getSelectedFile();
            txtRutaArchivo.setText(archivoSeleccionado.getAbsolutePath());
            btnProcesar.setEnabled(true);
            lblEstado.setText("Archivo seleccionado: " + archivoSeleccionado.getName());
            txtLog.setText("Archivo seleccionado: " + archivoSeleccionado.getAbsolutePath() + "\n\n");
        }
    }
    
    private void procesarArchivo(ActionEvent e) {
        String rutaArchivo = txtRutaArchivo.getText();
        
        if (rutaArchivo.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Debe seleccionar un archivo",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Deshabilitar botones durante el procesamiento
        btnProcesar.setEnabled(false);
        btnSeleccionar.setEnabled(false);
        
        // Configurar barra de progreso
        progressBar.setIndeterminate(true);
        progressBar.setString("Procesando...");
        lblEstado.setText("Procesando archivo, por favor espere...");
        
        // Limpiar log
        txtLog.setText("");
        
        // Procesar en un hilo separado para no bloquear la interfaz
        SwingWorker<FileProcessor.ProcessResult, String> worker = new SwingWorker<FileProcessor.ProcessResult, String>() {
            @Override
            protected FileProcessor.ProcessResult doInBackground() throws Exception {
                return processor.procesarArchivo(rutaArchivo);
            }
            
            @Override
            protected void done() {
                try {
                    FileProcessor.ProcessResult resultado = get();
                    
                    // Mostrar log en el área de texto
                    StringBuilder logCompleto = new StringBuilder();
                    for (String linea : resultado.getLog()) {
                        logCompleto.append(linea).append("\n");
                    }
                    txtLog.setText(logCompleto.toString());
                    
                    // Actualizar barra de progreso
                    progressBar.setIndeterminate(false);
                    progressBar.setValue(100);
                    progressBar.setString("Completado");
                    
                    // Actualizar estado
                    lblEstado.setText(String.format(
                        "Procesamiento completado: %d éxitos, %d errores",
                        resultado.getComandosExitosos(),
                        resultado.getComandosConError()
                    ));
                    
                    // Mostrar resumen
                    JOptionPane.showMessageDialog(CargarArchivoDialog.this,
                        String.format(
                            "Procesamiento completado:\n\n" +
                            "Líneas procesadas: %d\n" +
                            "Comandos exitosos: %d\n" +
                            "Comandos con error: %d\n" +
                            "Tasa de éxito: %.1f%%",
                            resultado.getLineasProcesadas(),
                            resultado.getComandosExitosos(),
                            resultado.getComandosConError(),
                            (resultado.getComandosExitosos() * 100.0) / 
                            Math.max(1, resultado.getComandosExitosos() + resultado.getComandosConError())
                        ),
                        "Procesamiento Completado",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    
                } catch (Exception ex) {
                    txtLog.setText("Error durante el procesamiento: " + ex.getMessage());
                    lblEstado.setText("Error en el procesamiento");
                    
                    JOptionPane.showMessageDialog(CargarArchivoDialog.this,
                        "Error durante el procesamiento:\n" + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                } finally {
                    // Rehabilitar botones
                    btnProcesar.setEnabled(true);
                    btnSeleccionar.setEnabled(true);
                    progressBar.setIndeterminate(false);
                }
            }
        };
        
        worker.execute();
    }
    
    private void configurarVentana() {
        pack();
        setLocationRelativeTo(getParent());
        setResizable(true);
        setMinimumSize(new Dimension(700, 500));
    }
}
