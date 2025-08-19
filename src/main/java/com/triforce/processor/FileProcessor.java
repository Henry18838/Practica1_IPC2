package com.triforce.processor;

import com.triforce.model.*;
import com.triforce.gui.*;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class FileProcessor {
    private List<String> log;
    private int lineasProcesadas;
    private int comandosExitosos;
    private int comandosConError;
    
    public FileProcessor() {
        this.log = new ArrayList<>();
        this.lineasProcesadas = 0;
        this.comandosExitosos = 0;
        this.comandosConError = 0;
    }
    
    public ProcessResult procesarArchivo(String rutaArchivo) {
        log.clear();
        lineasProcesadas = 0;
        comandosExitosos = 0;
        comandosConError = 0;
        
        log.add("=== INICIO DEL PROCESAMIENTO ===");
        log.add("Archivo: " + rutaArchivo);
        log.add("Fecha: " + LocalDate.now());
        log.add("Hora: " + LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        log.add("");
        
        try (BufferedReader reader = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int numeroLinea = 0;
            
            while ((linea = reader.readLine()) != null) {
                numeroLinea++;
                lineasProcesadas++;
                
                // Ignorar líneas vacías y comentarios
                if (linea.trim().isEmpty() || linea.trim().startsWith("#")) {
                    log.add("Línea " + numeroLinea + ": IGNORADA (vacía o comentario)");
                    continue;
                }
                
                log.add("Línea " + numeroLinea + ": " + linea);
                
                try {
                    procesarComando(linea.trim());
                    comandosExitosos++;
                    log.add("  ✅ ÉXITO");
                } catch (Exception e) {
                    comandosConError++;
                    log.add("  ❌ ERROR: " + e.getMessage());
                }
                
                log.add("");
            }
            
        } catch (IOException e) {
            log.add("❌ ERROR AL LEER ARCHIVO: " + e.getMessage());
            comandosConError++;
        }
        
        log.add("=== RESUMEN DEL PROCESAMIENTO ===");
        log.add("Líneas procesadas: " + lineasProcesadas);
        log.add("Comandos exitosos: " + comandosExitosos);
        log.add("Comandos con error: " + comandosConError);
        log.add("Tasa de éxito: " + String.format("%.1f%%", 
                (comandosExitosos * 100.0) / Math.max(1, comandosExitosos + comandosConError)));
        
        return new ProcessResult(log, lineasProcesadas, comandosExitosos, comandosConError);
    }
    
    private void procesarComando(String comando) throws Exception {
        String[] partes = comando.split(";");
        
        if (partes.length == 0) {
            throw new Exception("Comando vacío");
        }
        
        String tipoComando = partes[0].toUpperCase();
        
        switch (tipoComando) {
            case "CREAR_EVENTO":
                procesarCrearEvento(partes);
                break;
            case "REGISTRAR_PARTICIPANTE":
                procesarRegistrarParticipante(partes);
                break;
            case "INSCRIBIR_PARTICIPANTE":
                procesarInscribirParticipante(partes);
                break;
            case "REGISTRAR_PAGO":
                procesarRegistrarPago(partes);
                break;
            case "CREAR_ACTIVIDAD":
                procesarCrearActividad(partes);
                break;
            case "REGISTRAR_ASISTENCIA":
                procesarRegistrarAsistencia(partes);
                break;
            default:
                throw new Exception("Comando no reconocido: " + tipoComando);
        }
    }
    
    private void procesarCrearEvento(String[] partes) throws Exception {
        // CREAR_EVENTO;codigo;fecha;tipo;titulo;ubicacion;cupo;costo
        if (partes.length != 8) {
            throw new Exception("Formato incorrecto. Esperado: CREAR_EVENTO;codigo;fecha;tipo;titulo;ubicacion;cupo;costo");
        }
        
        try {
            Evento evento = new Evento();
            evento.setCodigo(partes[1]);
            
            // Parsear fecha (formato dd/MM/yyyy)
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            evento.setFecha(LocalDate.parse(partes[2], formatter));
            
            evento.setTipo(TipoEvento.valueOf(partes[3].toUpperCase()));
            evento.setTitulo(partes[4]);
            evento.setUbicacion(partes[5]);
            evento.setCupoMaximo(Integer.parseInt(partes[6]));
            evento.setCostoInscripcion(Double.parseDouble(partes[7]));
            
            // Verificar si ya existe
            List<Evento> eventos = EventoFormDialog.getListaEventos();
            for (Evento e : eventos) {
                if (e.getCodigo().equals(evento.getCodigo())) {
                    throw new Exception("Ya existe un evento con código: " + evento.getCodigo());
                }
            }
            
            eventos.add(evento);
            log.add("  → Evento creado: " + evento.getCodigo() + " - " + evento.getTitulo());
            
        } catch (NumberFormatException e) {
            throw new Exception("Error en formato numérico: " + e.getMessage());
        } catch (Exception e) {
            if (e.getMessage().startsWith("Ya existe")) {
                throw e;
            }
            throw new Exception("Error al crear evento: " + e.getMessage());
        }
    }
    
    private void procesarRegistrarParticipante(String[] partes) throws Exception {
        // REGISTRAR_PARTICIPANTE;nombre;tipo;institucion;correo
        if (partes.length != 5) {
            throw new Exception("Formato incorrecto. Esperado: REGISTRAR_PARTICIPANTE;nombre;tipo;institucion;correo");
        }
        
        try {
            Participante participante = new Participante();
            participante.setNombreCompleto(partes[1]);
            participante.setTipo(TipoParticipante.valueOf(partes[2].toUpperCase()));
            participante.setInstitucion(partes[3]);
            participante.setCorreoElectronico(partes[4].toLowerCase());
            
            // Verificar si ya existe
            List<Participante> participantes = ParticipanteFormDialog.getListaParticipantes();
            for (Participante p : participantes) {
                if (p.getCorreoElectronico().equals(participante.getCorreoElectronico())) {
                    throw new Exception("Ya existe un participante con correo: " + participante.getCorreoElectronico());
                }
            }
            
            participantes.add(participante);
            log.add("  → Participante registrado: " + participante.getNombreCompleto());
            
        } catch (Exception e) {
            throw new Exception("Error al registrar participante: " + e.getMessage());
        }
    }
    
    private void procesarInscribirParticipante(String[] partes) throws Exception {
        // INSCRIBIR_PARTICIPANTE;correo;codigo_evento;tipo_inscripcion
        if (partes.length != 4) {
            throw new Exception("Formato incorrecto. Esperado: INSCRIBIR_PARTICIPANTE;correo;codigo_evento;tipo_inscripcion");
        }
        
        try {
            String correo = partes[1].toLowerCase();
            String codigoEvento = partes[2];
            TipoInscripcion tipoInscripcion = TipoInscripcion.valueOf(partes[3].toUpperCase());
            
            // Verificar que existe el participante
            List<Participante> participantes = ParticipanteFormDialog.getListaParticipantes();
            boolean participanteExiste = false;
            for (Participante p : participantes) {
                if (p.getCorreoElectronico().equals(correo)) {
                    participanteExiste = true;
                    break;
                }
            }
            
            if (!participanteExiste) {
                throw new Exception("No existe participante con correo: " + correo);
            }
            
            // Verificar que existe el evento
            List<Evento> eventos = EventoFormDialog.getListaEventos();
            boolean eventoExiste = false;
            for (Evento e : eventos) {
                if (e.getCodigo().equals(codigoEvento)) {
                    eventoExiste = true;
                    break;
                }
            }
            
            if (!eventoExiste) {
                throw new Exception("No existe evento con código: " + codigoEvento);
            }
            
            // Verificar que no esté ya inscrito
            List<Inscripcion> inscripciones = InscripcionFormDialog.getListaInscripciones();
            for (Inscripcion i : inscripciones) {
                if (i.getCorreoParticipante().equals(correo) && 
                    i.getCodigoEvento().equals(codigoEvento)) {
                    throw new Exception("El participante ya está inscrito en este evento");
                }
            }
            
            Inscripcion inscripcion = new Inscripcion();
            inscripcion.setCorreoParticipante(correo);
            inscripcion.setCodigoEvento(codigoEvento);
            inscripcion.setTipo(tipoInscripcion);
            inscripcion.setValidada(false);
            
            inscripciones.add(inscripcion);
            log.add("  → Inscripción creada: " + correo + " en " + codigoEvento);
            
        } catch (Exception e) {
            throw new Exception("Error al inscribir participante: " + e.getMessage());
        }
    }
    
    private void procesarRegistrarPago(String[] partes) throws Exception {
        // REGISTRAR_PAGO;correo;codigo_evento;metodo_pago;monto
        if (partes.length != 5) {
            throw new Exception("Formato incorrecto. Esperado: REGISTRAR_PAGO;correo;codigo_evento;metodo_pago;monto");
        }
        
        try {
            String correo = partes[1].toLowerCase();
            String codigoEvento = partes[2];
            MetodoPago metodoPago = MetodoPago.valueOf(partes[3].toUpperCase());
            double monto = Double.parseDouble(partes[4]);
            
            // Verificar que existe la inscripción
            List<Inscripcion> inscripciones = InscripcionFormDialog.getListaInscripciones();
            Inscripcion inscripcionEncontrada = null;
            for (Inscripcion i : inscripciones) {
                if (i.getCorreoParticipante().equals(correo) && 
                    i.getCodigoEvento().equals(codigoEvento)) {
                    inscripcionEncontrada = i;
                    break;
                }
            }
            
            if (inscripcionEncontrada == null) {
                throw new Exception("No existe inscripción para: " + correo + " en evento " + codigoEvento);
            }
            
            Pago pago = new Pago();
            pago.setCorreoParticipante(correo);
            pago.setCodigoEvento(codigoEvento);
            pago.setMetodoPago(metodoPago);
            pago.setMonto(monto);
            
            List<Pago> pagos = PagoFormDialog.getListaPagos();
            pagos.add(pago);
            
            // Validar inscripción automáticamente
            inscripcionEncontrada.setValidada(true);
            
            log.add("  → Pago registrado: Q" + monto + " para " + correo);
            
        } catch (NumberFormatException e) {
            throw new Exception("Monto inválido: " + partes[4]);
        } catch (Exception e) {
            throw new Exception("Error al registrar pago: " + e.getMessage());
        }
    }
    
    private void procesarCrearActividad(String[] partes) throws Exception {
        // CREAR_ACTIVIDAD;codigo;codigo_evento;tipo;titulo;correo_encargado;hora_inicio;hora_fin;cupo
        if (partes.length != 9) {
            throw new Exception("Formato incorrecto. Esperado: CREAR_ACTIVIDAD;codigo;codigo_evento;tipo;titulo;correo_encargado;hora_inicio;hora_fin;cupo");
        }
        
        try {
            Actividad actividad = new Actividad();
            actividad.setCodigo(partes[1]);
            actividad.setCodigoEvento(partes[2]);
            actividad.setTipo(TipoActividad.valueOf(partes[3].toUpperCase()));
            actividad.setTitulo(partes[4]);
            actividad.setCorreoEncargado(partes[5].toLowerCase());
            
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
            actividad.setHoraInicio(LocalTime.parse(partes[6], timeFormatter));
            actividad.setHoraFin(LocalTime.parse(partes[7], timeFormatter));
            actividad.setCupoMaximo(Integer.parseInt(partes[8]));
            
            // Verificar que existe el evento
            List<Evento> eventos = EventoFormDialog.getListaEventos();
            boolean eventoExiste = false;
            for (Evento e : eventos) {
                if (e.getCodigo().equals(actividad.getCodigoEvento())) {
                    eventoExiste = true;
                    break;
                }
            }
            
            if (!eventoExiste) {
                throw new Exception("No existe evento con código: " + actividad.getCodigoEvento());
            }
            
            List<Actividad> actividades = ActividadFormDialog.getListaActividades();
            actividades.add(actividad);
            
            log.add("  → Actividad creada: " + actividad.getCodigo() + " - " + actividad.getTitulo());
            
        } catch (NumberFormatException e) {
            throw new Exception("Cupo inválido: " + partes[8]);
        } catch (Exception e) {
            throw new Exception("Error al crear actividad: " + e.getMessage());
        }
    }
    
    private void procesarRegistrarAsistencia(String[] partes) throws Exception {
        // REGISTRAR_ASISTENCIA;correo;codigo_actividad
        if (partes.length != 3) {
            throw new Exception("Formato incorrecto. Esperado: REGISTRAR_ASISTENCIA;correo;codigo_actividad");
        }
        
        try {
            String correo = partes[1].toLowerCase();
            String codigoActividad = partes[2];
            
            // Verificar que existe la actividad
            List<Actividad> actividades = ActividadFormDialog.getListaActividades();
            boolean actividadExiste = false;
            for (Actividad a : actividades) {
                if (a.getCodigo().equals(codigoActividad)) {
                    actividadExiste = true;
                    break;
                }
            }
            
            if (!actividadExiste) {
                throw new Exception("No existe actividad con código: " + codigoActividad);
            }
            
            // Verificar que el participante existe
            List<Participante> participantes = ParticipanteFormDialog.getListaParticipantes();
            boolean participanteExiste = false;
            for (Participante p : participantes) {
                if (p.getCorreoElectronico().equals(correo)) {
                    participanteExiste = true;
                    break;
                }
            }
            
            if (!participanteExiste) {
                throw new Exception("No existe participante con correo: " + correo);
            }
            
            // Verificar que no esté ya registrado
            List<Asistencia> asistencias = AsistenciaFormDialog.getListaAsistencias();
            for (Asistencia a : asistencias) {
                if (a.getCorreoParticipante().equals(correo) && 
                    a.getCodigoActividad().equals(codigoActividad)) {
                    throw new Exception("El participante ya tiene registrada su asistencia a esta actividad");
                }
            }
            
            Asistencia asistencia = new Asistencia();
            asistencia.setCorreoParticipante(correo);
            asistencia.setCodigoActividad(codigoActividad);
            
            asistencias.add(asistencia);
            log.add("  → Asistencia registrada: " + correo + " en " + codigoActividad);
            
        } catch (Exception e) {
            throw new Exception("Error al registrar asistencia: " + e.getMessage());
        }
    }
    
    // Clase interna para el resultado del procesamiento
    public static class ProcessResult {
        private List<String> log;
        private int lineasProcesadas;
        private int comandosExitosos;
        private int comandosConError;
        
        public ProcessResult(List<String> log, int lineasProcesadas, 
                           int comandosExitosos, int comandosConError) {
            this.log = log;
            this.lineasProcesadas = lineasProcesadas;
            this.comandosExitosos = comandosExitosos;
            this.comandosConError = comandosConError;
        }
        
        // Getters
        public List<String> getLog() { return log; }
        public int getLineasProcesadas() { return lineasProcesadas; }
        public int getComandosExitosos() { return comandosExitosos; }
        public int getComandosConError() { return comandosConError; }
    }
}
