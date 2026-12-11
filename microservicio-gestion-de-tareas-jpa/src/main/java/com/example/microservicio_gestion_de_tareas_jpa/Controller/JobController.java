package com.example.microservicio_gestion_de_tareas_jpa.Controller;

import java.net.URI;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.microservicio_gestion_de_tareas_jpa.DTO.JobDTO;
import com.example.microservicio_gestion_de_tareas_jpa.Service.Job.JobService;
import jakarta.validation.Valid;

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