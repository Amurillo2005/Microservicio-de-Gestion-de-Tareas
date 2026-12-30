package demo.microservicio_gestion_de_tareas_jdbc.Controllers;

import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import demo.microservicio_gestion_de_tareas_jdbc.DTO.JobDTO;
import demo.microservicio_gestion_de_tareas_jdbc.Services.JobService.JobService;
import jakarta.validation.Valid;
import java.util.UUID;

@RestController
@RequestMapping("/tasks")
public class JobController {
    
    private final JobService jobService;

    public JobController(JobService jobService){
        this.jobService = jobService;
    }
    
    @PostMapping("/{taskId}/schedule")
    public ResponseEntity<JobDTO> scheduleJob(@PathVariable UUID taskId, @Valid @RequestBody JobDTO jobDTO){
        JobDTO jobCreated = jobService.scheduleJob(taskId, jobDTO);
        return ResponseEntity.created(URI.create("/jobs/" + jobCreated.getId())).body(jobCreated);
    }

    @PostMapping("/schedule")
    public ResponseEntity<JobDTO> scheduleReport(@Valid @RequestBody JobDTO jobDTO) {

        JobDTO jobCreated = jobService.scheduleReport(jobDTO);

        return ResponseEntity.created(URI.create("/jobs/" + jobCreated.getId())).body(jobCreated);
    }
}
