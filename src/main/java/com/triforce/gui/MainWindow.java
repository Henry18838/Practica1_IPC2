package com.triforce.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainWindow extends JFrame {
    // Componentes principales
    private JDesktopPane desktopPane;  // Área donde se abren ventanas internas
    private JMenuBar menuBar;          // Barra de menú superior
    private JLabel statusLabel;        // Etiqueta de estado en la parte inferior
    
    // Constructor
    public MainWindow() {
        initComponents();
        configurarVentana();
    }
    
    private void initComponents() {
        // Crear el panel principal donde se abrirán las ventanas internas
        desktopPane = new JDesktopPane();
        desktopPane.setBackground(new Color(240, 240, 240));
        
        // Crear la barra de menú
        crearMenu();
        
        // Crear panel de estado en la parte inferior
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusPanel.setBorder(BorderFactory.createEtchedBorder());
        statusLabel = new JLabel("Sistema listo");
        statusPanel.add(statusLabel);
        
        // Agregar componentes a la ventana
        setLayout(new BorderLayout());
        add(desktopPane, BorderLayout.CENTER);
        add(statusPanel, BorderLayout.SOUTH);
    }
    
    private void crearMenu() {
        menuBar = new JMenuBar();
        
        // ===== MENÚ ARCHIVO =====
        JMenu menuArchivo = new JMenu("Archivo");
        menuArchivo.setMnemonic('A');  // Alt + A para abrir
        
        JMenuItem itemCargarArchivo = new JMenuItem("Cargar Archivo");
        itemCargarArchivo.setIcon(UIManager.getIcon("FileView.fileIcon"));
        itemCargarArchivo.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, KeyEvent.CTRL_DOWN_MASK));
        itemCargarArchivo.addActionListener(e -> abrirVentanaCargarArchivo());
        
        JMenuItem itemSalir = new JMenuItem("Salir");
        itemSalir.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, KeyEvent.CTRL_DOWN_MASK));
        itemSalir.addActionListener(e -> salir());
        
        menuArchivo.add(itemCargarArchivo);
        menuArchivo.addSeparator();
        menuArchivo.add(itemSalir);
        
        // ===== MENÚ EVENTOS =====
        JMenu menuEventos = new JMenu("Eventos");
        menuEventos.setMnemonic('E');
        
        JMenuItem itemNuevoEvento = new JMenuItem("Nuevo Evento");
        itemNuevoEvento.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_E, KeyEvent.CTRL_DOWN_MASK));
        itemNuevoEvento.addActionListener(e -> abrirVentanaEvento());
        
        JMenuItem itemVerEventos = new JMenuItem("Ver Eventos");
        itemVerEventos.addActionListener(e -> abrirVentanaListaEventos());
        
        menuEventos.add(itemNuevoEvento);
        menuEventos.add(itemVerEventos);
        
        // ===== MENÚ PARTICIPANTES =====
        JMenu menuParticipantes = new JMenu("Participantes");
        menuParticipantes.setMnemonic('P');
        
        JMenuItem itemNuevoParticipante = new JMenuItem("Nuevo Participante");
        itemNuevoParticipante.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_P, KeyEvent.CTRL_DOWN_MASK));
        itemNuevoParticipante.addActionListener(e -> abrirVentanaParticipante());
        
        JMenuItem itemVerParticipantes = new JMenuItem("Ver Participantes");
        itemVerParticipantes.addActionListener(e -> abrirVentanaListaParticipantes());
        
        menuParticipantes.add(itemNuevoParticipante);
        menuParticipantes.add(itemVerParticipantes);
        
        // ===== MENÚ INSCRIPCIONES =====
        JMenu menuInscripciones = new JMenu("Inscripciones");
        menuInscripciones.setMnemonic('I');
        
        JMenuItem itemNuevaInscripcion = new JMenuItem("Nueva Inscripción");
        itemNuevaInscripcion.addActionListener(e -> abrirVentanaInscripcion());
        
        JMenuItem itemRegistrarPago = new JMenuItem("Registrar Pago");
        itemRegistrarPago.addActionListener(e -> abrirVentanaPago());
        
        JMenuItem itemValidarInscripcion = new JMenuItem("Validar Inscripción");
        itemValidarInscripcion.addActionListener(e -> abrirVentanaValidar());
        
        menuInscripciones.add(itemNuevaInscripcion);
        menuInscripciones.add(itemRegistrarPago);
        menuInscripciones.add(itemValidarInscripcion);
        
        // ===== MENÚ ACTIVIDADES =====
        JMenu menuActividades = new JMenu("Actividades");
        
        JMenuItem itemNuevaActividad = new JMenuItem("Nueva Actividad");
        itemNuevaActividad.addActionListener(e -> abrirVentanaActividad());
        
        JMenuItem itemRegistrarAsistencia = new JMenuItem("Registrar Asistencia");
        itemRegistrarAsistencia.addActionListener(e -> abrirVentanaAsistencia());
        
        menuActividades.add(itemNuevaActividad);
        menuActividades.add(itemRegistrarAsistencia);
        
        // ===== MENÚ REPORTES =====
        JMenu menuReportes = new JMenu("Reportes");
        menuReportes.setMnemonic('R');
        
        JMenuItem itemReporteEventos = new JMenuItem("Reporte de Eventos");
        itemReporteEventos.addActionListener(e -> abrirVentanaReporteEventos());
        
        JMenuItem itemReporteParticipantes = new JMenuItem("Reporte de Participantes");
        itemReporteParticipantes.addActionListener(e -> abrirVentanaReporteParticipantes());
        
        JMenuItem itemReporteActividades = new JMenuItem("Reporte de Actividades");
        itemReporteActividades.addActionListener(e -> abrirVentanaReporteActividades());
        
        JMenuItem itemGenerarCertificado = new JMenuItem("Generar Certificado");
        itemGenerarCertificado.addActionListener(e -> abrirVentanaCertificado());
        
        menuReportes.add(itemReporteEventos);
        menuReportes.add(itemReporteParticipantes);
        menuReportes.add(itemReporteActividades);
        menuReportes.addSeparator();
        menuReportes.add(itemGenerarCertificado);
        
        // ===== MENÚ AYUDA =====
        JMenu menuAyuda = new JMenu("Ayuda");
        menuAyuda.setMnemonic('Y');
        
        JMenuItem itemAcercaDe = new JMenuItem("Acerca de");
        itemAcercaDe.addActionListener(e -> mostrarAcercaDe());
        
        menuAyuda.add(itemAcercaDe);
        
        // Agregar todos los menús a la barra
        menuBar.add(menuArchivo);
        menuBar.add(menuEventos);
        menuBar.add(menuParticipantes);
        menuBar.add(menuInscripciones);
        menuBar.add(menuActividades);
        menuBar.add(menuReportes);
        menuBar.add(menuAyuda);
        
        setJMenuBar(menuBar);
    }
    
    private void configurarVentana() {
        setTitle("Sistema de Eventos - Reino de Hyrule");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);  // Centrar en pantalla
        
        // Icono de la aplicación 
        try {
            Image icon = new ImageIcon(getClass().getResource("/icon.png")).getImage();
            setIconImage(icon);
        } catch (Exception e) {
      
        }
    }
    
    // ===== MÉTODOS PARA ABRIR VENTANAS =====
    
    private void abrirVentanaCargarArchivo() {
    actualizarEstado("Abriendo ventana de carga de archivo...");
    CargarArchivoDialog dialog = new CargarArchivoDialog(this);
    dialog.setVisible(true);
}
    
   private void abrirVentanaEvento() {
    actualizarEstado("Abriendo formulario de evento...");
    EventoFormDialog dialog = new EventoFormDialog(this);
    dialog.setVisible(true);
}

    
    private void abrirVentanaListaEventos() {
    actualizarEstado("Mostrando lista de eventos...");
    ListaEventosDialog dialog = new ListaEventosDialog(this);
    dialog.setVisible(true);
}

    
    private void abrirVentanaParticipante() {
    actualizarEstado("Abriendo formulario de participante...");
    ParticipanteFormDialog dialog = new ParticipanteFormDialog(this);
    dialog.setVisible(true);
}
    
   private void abrirVentanaListaParticipantes() {
    actualizarEstado("Mostrando lista de participantes...");
    ListaParticipantesDialog dialog = new ListaParticipantesDialog(this);
    dialog.setVisible(true);
}
    
   private void abrirVentanaInscripcion() {
    actualizarEstado("Abriendo formulario de inscripción...");
    InscripcionFormDialog dialog = new InscripcionFormDialog(this);
    dialog.setVisible(true);
}
    
   private void abrirVentanaPago() {
    actualizarEstado("Abriendo formulario de pago...");
    PagoFormDialog dialog = new PagoFormDialog(this);
    dialog.setVisible(true);
}
    
  private void abrirVentanaValidar() {
    actualizarEstado("Abriendo validación de inscripción...");
    ValidarInscripcionDialog dialog = new ValidarInscripcionDialog(this);
    dialog.setVisible(true);
}
    
private void abrirVentanaActividad() {
    actualizarEstado("Abriendo formulario de actividad...");
    ActividadFormDialog dialog = new ActividadFormDialog(this);
    dialog.setVisible(true);
}
private void abrirVentanaAsistencia() {
    actualizarEstado("Registrando asistencia...");
    AsistenciaFormDialog dialog = new AsistenciaFormDialog(this);
    dialog.setVisible(true);
}
    
   private void abrirVentanaReporteEventos() {
    actualizarEstado("Generando reporte de eventos...");
    ReporteEventosDialog dialog = new ReporteEventosDialog(this);
    dialog.setVisible(true);
}
    
 private void abrirVentanaReporteParticipantes() {
    actualizarEstado("Generando reporte de participantes...");
    ReporteParticipantesDialog dialog = new ReporteParticipantesDialog(this);
    dialog.setVisible(true);
}

private void abrirVentanaReporteActividades() {
    actualizarEstado("Generando reporte de actividades...");
    ReporteActividadesDialog dialog = new ReporteActividadesDialog(this);
    dialog.setVisible(true);
}

    
   private void abrirVentanaCertificado() {
    actualizarEstado("Generando certificado...");
    CertificadoDialog dialog = new CertificadoDialog(this);
    dialog.setVisible(true);
}
    
    private void mostrarAcercaDe() {
        JOptionPane.showMessageDialog(this,
            "Sistema de Eventos - Reino de Hyrule\n" +
            "Versión 1.0\n" +
            "Desarrollado por: Henry Champet\n" +
            "Universidad: CUNOC\n" +
            "Curso: IPC2 - 2025",
            "Acerca de",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void salir() {
        int opcion = JOptionPane.showConfirmDialog(this,
            "¿Está seguro que desea salir?",
            "Confirmar salida",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
            
        if (opcion == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
    
    // Método para actualizar el estado
    public void actualizarEstado(String mensaje) {
        statusLabel.setText(mensaje);
    }
}
