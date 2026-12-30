package demo.microservicio_gestion_de_tareas_jdbc.Services.JobService;

import demo.microservicio_gestion_de_tareas_jdbc.DTO.JobDTO;
import java.util.UUID;

public interface JobService {
    JobDTO scheduleJob(UUID taskId, JobDTO jobDTO);
    JobDTO scheduleReport(JobDTO jobDTO);
}
