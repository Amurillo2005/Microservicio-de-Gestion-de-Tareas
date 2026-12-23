package com.example.microservicio_gestion_de_tareas_jpa.Service.PdfReportService;

import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.openpdf.text.Document;
import org.openpdf.text.Paragraph;
import org.openpdf.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;
import com.example.microservicio_gestion_de_tareas_jpa.DTO.TaskDTO;

@Service
public class PdfReportService {
    public void generatePdfReport(List<TaskDTO> completedTasks, LocalDateTime fechaGeneracion) {
        String projectPath = System.getProperty("user.dir");
        Path reportsDirectory = Paths.get(projectPath, "reports");
        Path filePath = reportsDirectory.resolve("reporte_tareas_completadas.pdf");
        Document document = new Document();

        try {
            Files.createDirectories(reportsDirectory);
            PdfWriter.getInstance(document, new FileOutputStream(filePath.toFile()));

            document.open();
            document.add(new Paragraph("REPORTE DE TAREAS COMPLETADAS"));
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            document.add(new Paragraph("Fecha de generación: " + fechaGeneracion.format(formatter)));
            document.add(new Paragraph("Total de tareas completadas: " + completedTasks.size()));
            if (completedTasks.isEmpty()) {
                document.add(new Paragraph("No hay tareas completadas."));
            }
            for (TaskDTO task : completedTasks) {
                document.add(new Paragraph("Id: " + task.getId()));
                document.add(new Paragraph("Título: " + task.getTitle()));
                document.add(new Paragraph("Descripción: " + task.getDescription()));
                document.add(new Paragraph("Estado: " + task.getStatus()));
                document.add(new Paragraph("Asignado a: " + task.getAssignedTo()));
                document.add(new Paragraph("Fecha de vencimiento: " + task.getDueDate()));
                document.add(new Paragraph(" "));
            }
            document.close();
        } catch (Exception e) {
            throw new RuntimeException("Error al generar el PDF", e);
        }
    }
}
