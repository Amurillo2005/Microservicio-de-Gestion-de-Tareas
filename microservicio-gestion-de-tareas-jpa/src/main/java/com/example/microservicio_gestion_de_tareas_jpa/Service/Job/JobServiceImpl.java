package com.example.microservicio_gestion_de_tareas_jpa.Service.Job;


import java.util.UUID;
import org.springframework.stereotype.Service;
import com.example.microservicio_gestion_de_tareas_jpa.DTO.JobDTO;
import com.example.microservicio_gestion_de_tareas_jpa.Exception.TaskNotFoundException;
import com.example.microservicio_gestion_de_tareas_jpa.JobType.JobType;
import com.example.microservicio_gestion_de_tareas_jpa.Mapper.JobMapper;
import com.example.microservicio_gestion_de_tareas_jpa.Model.Job;
import com.example.microservicio_gestion_de_tareas_jpa.Model.Task;
import com.example.microservicio_gestion_de_tareas_jpa.Repository.JobRepository;
import com.example.microservicio_gestion_de_tareas_jpa.Repository.TaskRepository;

@Service
public class JobServiceImpl implements JobService {
    private final JobRepository repo;
    private final JobMapper mapper;
    private final TaskRepository repoTask;

    public JobServiceImpl(JobRepository repo, JobMapper mapper, TaskRepository repoTask){
        this.mapper = mapper;
        this.repo = repo;
        this.repoTask = repoTask;
    }

    @Override
    public JobDTO scheduleJob(UUID taskId, JobDTO jobDTO) {
        if (jobDTO.getType() != JobType.DUE_DATE_REMINDER) {
            throw new IllegalArgumentException("Este endpoint solamente permite programar recordatorios");
        }

        Task task = repoTask.findById(taskId).orElseThrow(() -> new TaskNotFoundException("No se encontró la tarea con el id: " + taskId));
        Job job = mapper.toEntity(jobDTO);
        job.setTaskId(task.getId());
        if (job.getScheduledAt().isAfter(task.getDueDate())) {
            throw new IllegalArgumentException("La fecha de programación del recordatorio no puede ser posterior a la fecha de vencimiento de la tarea");
        }
        return mapper.toDTO(repo.save(job));
    }

    @Override
    public JobDTO scheduleReport(JobDTO jobDTO) {
        if(jobDTO.getType() != JobType.COMPLETED_TASKS_REPORT){
            throw new IllegalArgumentException("El tipo de trabajo debe ser COMPLETED_TASKS_REPORT");
        }
        Job job = mapper.toEntity(jobDTO);
        return mapper.toDTO(repo.save(job));
    }
}
