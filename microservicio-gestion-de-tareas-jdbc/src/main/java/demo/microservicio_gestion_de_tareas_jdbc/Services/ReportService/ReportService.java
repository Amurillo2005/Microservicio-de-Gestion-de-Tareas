package demo.microservicio_gestion_de_tareas_jdbc.Services.ReportService;

import org.springframework.stereotype.Service;
import demo.microservicio_gestion_de_tareas_jdbc.Services.PdfReportService.PdfReportService;
import demo.microservicio_gestion_de_tareas_jdbc.Services.TaskService.TaskService;
import demo.microservicio_gestion_de_tareas_jdbc.TaskStatus.TaskStatus;
import java.util.List;
import demo.microservicio_gestion_de_tareas_jdbc.DTO.TaskDTO;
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
