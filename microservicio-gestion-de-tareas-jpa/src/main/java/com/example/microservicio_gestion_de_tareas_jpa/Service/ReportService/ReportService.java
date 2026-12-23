package com.example.microservicio_gestion_de_tareas_jpa.Service.ReportService;

import org.springframework.stereotype.Service;

import com.example.microservicio_gestion_de_tareas_jpa.Service.PdfReportService.PdfReportService;
import com.example.microservicio_gestion_de_tareas_jpa.Service.Task.TaskService;
import com.example.microservicio_gestion_de_tareas_jpa.TaskStatus.TaskStatus;
import java.util.List;
import com.example.microservicio_gestion_de_tareas_jpa.DTO.TaskDTO;
import java.time.LocalDateTime;

@Service
public class ReportService {

    private final TaskService taskService;
    private final PdfReportService pdfReportService;

    public ReportService(TaskService taskService, PdfReportService pdfReportService){
        this.taskService = taskService;
        this.pdfReportService = pdfReportService;
    }

    public void executeReport(){

        LocalDateTime fechaGeneracion = LocalDateTime.now();
        List<TaskDTO> completedTasks =taskService.getTasksByStatus(TaskStatus.COMPLETED);

        pdfReportService.generatePdfReport(completedTasks, fechaGeneracion);
    }
}
