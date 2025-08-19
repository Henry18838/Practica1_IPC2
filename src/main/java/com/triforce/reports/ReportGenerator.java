package com.triforce.reports;

import com.triforce.model.*;
import com.triforce.gui.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ReportGenerator {
    
    public static String generarReporteEventos() {
        StringBuilder html = new StringBuilder();
        List<Evento> eventos = EventoFormDialog.getListaEventos();
        
        html.append(getHTMLHeader("Reporte de Eventos"));
        html.append("<h1>📅 Reporte de Eventos</h1>");
        html.append("<p><strong>Fecha de generación:</strong> ")
            .append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")))
            .append("</p>");
        
        if (eventos.isEmpty()) {
            html.append("<div class='alert'>⚠️ No hay eventos registrados</div>");
        } else {
            html.append("<table>");
            html.append("<tr>");
            html.append("<th>Código</th>");
            html.append("<th>Fecha</th>");
            html.append("<th>Tipo</th>");
            html.append("<th>Título</th>");
            html.append("<th>Ubicación</th>");
            html.append("<th>Cupo</th>");
            html.append("<th>Costo</th>");
            html.append("<th>Estado</th>");
            html.append("</tr>");
            
            for (Evento evento : eventos) {
                html.append("<tr>");
                html.append("<td>").append(evento.getCodigo()).append("</td>");
                html.append("<td>").append(evento.getFechaFormateada()).append("</td>");
                html.append("<td>").append(evento.getTipo()).append("</td>");
                html.append("<td>").append(evento.getTitulo()).append("</td>");
                html.append("<td>").append(evento.getUbicacion()).append("</td>");
                html.append("<td>").append(evento.getCupoMaximo()).append("</td>");
                html.append("<td>Q ").append(String.format("%.2f", evento.getCostoInscripcion())).append("</td>");
                html.append("<td>").append(evento.esGratuito() ? "🆓 Gratuito" : "💰 Pago").append("</td>");
                html.append("</tr>");
            }
            
            html.append("</table>");
            
            // Estadísticas
            html.append("<h2>📊 Estadísticas</h2>");
            html.append("<div class='stats'>");
            html.append("<p><strong>Total de eventos:</strong> ").append(eventos.size()).append("</p>");
            
            int gratuitos = 0;
            int pago = 0;
            for (Evento e : eventos) {
                if (e.esGratuito()) {
                    gratuitos++;
                } else {
                    pago++;
                }
            }
            
            html.append("<p><strong>Eventos gratuitos:</strong> ").append(gratuitos).append("</p>");
            html.append("<p><strong>Eventos de pago:</strong> ").append(pago).append("</p>");
            html.append("</div>");
        }
        
        html.append(getHTMLFooter());
        return html.toString();
    }
    
    public static String generarReporteParticipantes() {
        StringBuilder html = new StringBuilder();
        List<Participante> participantes = ParticipanteFormDialog.getListaParticipantes();
        
        html.append(getHTMLHeader("Reporte de Participantes"));
        html.append("<h1>👥 Reporte de Participantes</h1>");
        html.append("<p><strong>Fecha de generación:</strong> ")
            .append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")))
            .append("</p>");
        
        if (participantes.isEmpty()) {
            html.append("<div class='alert'>⚠️ No hay participantes registrados</div>");
        } else {
            html.append("<table>");
            html.append("<tr>");
            html.append("<th>Nombre Completo</th>");
            html.append("<th>Tipo</th>");
            html.append("<th>Institución</th>");
            html.append("<th>Correo</th>");
            html.append("<th>Inscripciones</th>");
            html.append("</tr>");
            
            List<Inscripcion> inscripciones = InscripcionFormDialog.getListaInscripciones();
            
            for (Participante participante : participantes) {
                int numInscripciones = 0;
                for (Inscripcion i : inscripciones) {
                    if (i.getCorreoParticipante().equals(participante.getCorreoElectronico())) {
                        numInscripciones++;
                    }
                }
                
                html.append("<tr>");
                html.append("<td>").append(participante.getNombreCompleto()).append("</td>");
                html.append("<td>").append(participante.getTipo()).append("</td>");
                html.append("<td>").append(participante.getInstitucion()).append("</td>");
                html.append("<td>").append(participante.getCorreoElectronico()).append("</td>");
                html.append("<td>").append(numInscripciones).append("</td>");
                html.append("</tr>");
            }
            
            html.append("</table>");
            
            // Estadísticas
            html.append("<h2>📊 Estadísticas</h2>");
            html.append("<div class='stats'>");
            html.append("<p><strong>Total de participantes:</strong> ").append(participantes.size()).append("</p>");
            
            int estudiantes = 0, profesionales = 0, invitados = 0;
            for (Participante p : participantes) {
                switch (p.getTipo()) {
                    case ESTUDIANTE: estudiantes++; break;
                    case PROFESIONAL: profesionales++; break;
                    case INVITADO: invitados++; break;
                }
            }
            
            html.append("<p><strong>Estudiantes:</strong> ").append(estudiantes).append("</p>");
            html.append("<p><strong>Profesionales:</strong> ").append(profesionales).append("</p>");
            html.append("<p><strong>Invitados:</strong> ").append(invitados).append("</p>");
            html.append("</div>");
        }
        
        html.append(getHTMLFooter());
        return html.toString();
    }
    
    public static String generarReporteActividades() {
        StringBuilder html = new StringBuilder();
        List<Actividad> actividades = ActividadFormDialog.getListaActividades();
        
        html.append(getHTMLHeader("Reporte de Actividades"));
        html.append("<h1>🎯 Reporte de Actividades</h1>");
        html.append("<p><strong>Fecha de generación:</strong> ")
            .append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")))
            .append("</p>");
        
        if (actividades.isEmpty()) {
            html.append("<div class='alert'>⚠️ No hay actividades registradas</div>");
        } else {
            html.append("<table>");
            html.append("<tr>");
            html.append("<th>Código</th>");
            html.append("<th>Evento</th>");
            html.append("<th>Tipo</th>");
            html.append("<th>Título</th>");
            html.append("<th>Encargado</th>");
            html.append("<th>Horario</th>");
            html.append("<th>Cupo</th>");
            html.append("<th>Asistentes</th>");
            html.append("</tr>");
            
            List<Asistencia> asistencias = AsistenciaFormDialog.getListaAsistencias();
            List<Evento> eventos = EventoFormDialog.getListaEventos();
            
            for (Actividad actividad : actividades) {
                // Contar asistentes
                int numAsistentes = 0;
                for (Asistencia a : asistencias) {
                    if (a.getCodigoActividad().equals(actividad.getCodigo())) {
                        numAsistentes++;
                    }
                }
                
                // Buscar título del evento
                String tituloEvento = "Desconocido";
                for (Evento e : eventos) {
                    if (e.getCodigo().equals(actividad.getCodigoEvento())) {
                        tituloEvento = e.getTitulo();
                        break;
                    }
                }
                
                html.append("<tr>");
                html.append("<td>").append(actividad.getCodigo()).append("</td>");
                html.append("<td>").append(tituloEvento).append("</td>");
                html.append("<td>").append(actividad.getTipo()).append("</td>");
                html.append("<td>").append(actividad.getTitulo()).append("</td>");
                html.append("<td>").append(actividad.getCorreoEncargado()).append("</td>");
                html.append("<td>").append(actividad.getHoraInicioFormateada())
                    .append(" - ").append(actividad.getHoraFinFormateada()).append("</td>");
                html.append("<td>").append(actividad.getCupoMaximo()).append("</td>");
                html.append("<td>").append(numAsistentes).append("</td>");
                html.append("</tr>");
            }
            
            html.append("</table>");
            
            // Estadísticas
            html.append("<h2>📊 Estadísticas</h2>");
            html.append("<div class='stats'>");
            html.append("<p><strong>Total de actividades:</strong> ").append(actividades.size()).append("</p>");
            html.append("<p><strong>Total de asistencias:</strong> ").append(asistencias.size()).append("</p>");
            html.append("</div>");
        }
        
        html.append(getHTMLFooter());
        return html.toString();
    }
    
    public static String generarCertificado(String correoParticipante, String codigoEvento) {
        StringBuilder html = new StringBuilder();
        
        // Buscar participante
        List<Participante> participantes = ParticipanteFormDialog.getListaParticipantes();
        Participante participante = null;
        for (Participante p : participantes) {
            if (p.getCorreoElectronico().equals(correoParticipante)) {
                participante = p;
                break;
            }
        }
        
        // Buscar evento
        List<Evento> eventos = EventoFormDialog.getListaEventos();
        Evento evento = null;
        for (Evento e : eventos) {
            if (e.getCodigo().equals(codigoEvento)) {
                evento = e;
                break;
            }
        }
        
        if (participante == null || evento == null) {
            html.append(getHTMLHeader("Error en Certificado"));
            html.append("<div class='alert'>❌ No se pudo generar el certificado. Participante o evento no encontrado.</div>");
            html.append(getHTMLFooter());
            return html.toString();
        }
        
        // Verificar que esté inscrito y validado
        List<Inscripcion> inscripciones = InscripcionFormDialog.getListaInscripciones();
        boolean inscritoYValidado = false;
        for (Inscripcion i : inscripciones) {
            if (i.getCorreoParticipante().equals(correoParticipante) && 
                i.getCodigoEvento().equals(codigoEvento) && 
                i.isValidada()) {
                inscritoYValidado = true;
                break;
            }
        }
        
        if (!inscritoYValidado) {
            html.append(getHTMLHeader("Error en Certificado"));
            html.append("<div class='alert'>❌ El participante no está inscrito o su inscripción no está validada.</div>");
            html.append(getHTMLFooter());
            return html.toString();
        }
        
        html.append(getHTMLHeaderCertificado("Certificado de Participación"));
        
        html.append("<div class='certificado'>");
        html.append("<div class='header-cert'>");
        html.append("<h1>🏆 CERTIFICADO DE PARTICIPACIÓN</h1>");
        html.append("<h2>Reino de Hyrule - Sistema de Eventos</h2>");
        html.append("</div>");
        
        html.append("<div class='content-cert'>");
        html.append("<p class='otorgado'>Se otorga el presente certificado a:</p>");
        html.append("<h2 class='nombre'>").append(participante.getNombreCompleto()).append("</h2>");
        
        html.append("<p class='descripcion'>Por su participación en el evento:</p>");
        html.append("<h3 class='evento'>").append(evento.getTitulo()).append("</h3>");
        
        html.append("<div class='detalles'>");
        html.append("<p><strong>Tipo de evento:</strong> ").append(evento.getTipo()).append("</p>");
        html.append("<p><strong>Fecha:</strong> ").append(evento.getFechaFormateada()).append("</p>");
        html.append("<p><strong>Ubicación:</strong> ").append(evento.getUbicacion()).append("</p>");
        html.append("<p><strong>Participante:</strong> ").append(participante.getTipo()).append("</p>");
        html.append("<p><strong>Institución:</strong> ").append(participante.getInstitucion()).append("</p>");
        html.append("</div>");
        
        html.append("<div class='firma'>");
        html.append("<p><strong>Fecha de emisión:</strong> ")
            .append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")))
            .append("</p>");
        html.append("<br><br>");
        html.append("<p>_____________________________</p>");
        html.append("<p><strong>Sistema de Eventos Hyrule</strong></p>");
        html.append("<p>Código de verificación: ").append(evento.getCodigo()).append("-").append(correoParticipante.hashCode()).append("</p>");
        html.append("</div>");
        
        html.append("</div>");
        html.append("</div>");
        
        html.append(getHTMLFooter());
        return html.toString();
    }
    
    public static void guardarReporte(String contenidoHTML, String nombreArchivo) throws IOException {
        String rutaCompleta = "output/" + nombreArchivo;
        
        // Crear directorio si no existe
        File directorio = new File("output");
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
        
        try (FileWriter writer = new FileWriter(rutaCompleta, false)) {
            writer.write(contenidoHTML);
        }
    }
    
    private static String getHTMLHeader(String titulo) {
        return """
            <!DOCTYPE html>
            <html lang="es">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>""" + titulo + """
                </title>
                <style>
                    body {
                        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                        margin: 20px;
                        background-color: #f5f5f5;
                        color: #333;
                    }
                    .container {
                        max-width: 1200px;
                        margin: 0 auto;
                        background-color: white;
                        padding: 30px;
                        border-radius: 10px;
                        box-shadow: 0 2px 10px rgba(0,0,0,0.1);
                    }
                    h1 {
                        color: #2c3e50;
                        text-align: center;
                        margin-bottom: 30px;
                        font-size: 2.5em;
                    }
                    h2 {
                        color: #34495e;
                        border-bottom: 2px solid #3498db;
                        padding-bottom: 10px;
                    }
                    table {
                        width: 100%;
                        border-collapse: collapse;
                        margin: 20px 0;
                        background-color: white;
                    }
                    th, td {
                        border: 1px solid #ddd;
                        padding: 12px;
                        text-align: left;
                    }
                    th {
                        background-color: #3498db;
                        color: white;
                        font-weight: bold;
                    }
                    tr:nth-child(even) {
                        background-color: #f9f9f9;
                    }
                    tr:hover {
                        background-color: #f0f8ff;
                    }
                    .alert {
                        background-color: #fff3cd;
                        border: 1px solid #ffeaa7;
                        color: #856404;
                        padding: 15px;
                        border-radius: 5px;
                        margin: 20px 0;
                        text-align: center;
                        font-size: 1.1em;
                    }
                    .stats {
                        background-color: #e8f5e8;
                        border: 1px solid #27ae60;
                        padding: 20px;
                        border-radius: 5px;
                        margin: 20px 0;
                    }
                    .stats p {
                        margin: 5px 0;
                        font-size: 1.1em;
                    }
                </style>
            </head>
            <body>
                <div class="container">
            """;
    }
    
    private static String getHTMLHeaderCertificado(String titulo) {
        return """
            <!DOCTYPE html>
            <html lang="es">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>""" + titulo + """
                </title>
                <style>
                    body {
                        font-family: 'Georgia', serif;
                        margin: 0;
                        padding: 20px;
                        background: linear-gradient(45deg, #f0f8ff, #e6f3ff);
                    }
                    .certificado {
                        max-width: 800px;
                        margin: 0 auto;
                        background: white;
                        border: 10px solid #3498db;
                        border-radius: 20px;
                        padding: 50px;
                        text-align: center;
                        box-shadow: 0 10px 30px rgba(0,0,0,0.2);
                    }
                    .header-cert h1 {
                        font-size: 3em;
                        color: #2c3e50;
                        margin: 0;
                        text-shadow: 2px 2px 4px rgba(0,0,0,0.1);
                    }
                    .header-cert h2 {
                        font-size: 1.5em;
                        color: #34495e;
                        margin: 10px 0 40px 0;
                    }
                    .otorgado {
                        font-size: 1.3em;
                        margin: 30px 0 10px 0;
                        color: #555;
                    }
                    .nombre {
                        font-size: 2.5em;
                        color: #e74c3c;
                        margin: 20px 0;
                        text-decoration: underline;
                        text-decoration-color: #3498db;
                    }
                    .descripcion {
                        font-size: 1.2em;
                        margin: 30px 0 10px 0;
                        color: #555;
                    }
                    .evento {
                        font-size: 2em;
                        color: #27ae60;
                        margin: 20px 0 40px 0;
                        font-style: italic;
                    }
                    .detalles {
                        background-color: #f8f9fa;
                        padding: 20px;
                        border-radius: 10px;
                        margin: 30px 0;
                        text-align: left;
                        display: inline-block;
                    }
                    .detalles p {
                        margin: 8px 0;
                        font-size: 1.1em;
                    }
                    .firma {
                        margin-top: 50px;
                        font-size: 1.1em;
                    }
                </style>
            </head>
            <body>
            """;
    }
    
    private static String getHTMLFooter() {
        return """
                </div>
            </body>
            </html>
            """;
    }
}
