package demo.microservicio_gestion_de_tareas_jdbc.Services.JobService;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import demo.microservicio_gestion_de_tareas_jdbc.Repository.JobRepository;
import demo.microservicio_gestion_de_tareas_jdbc.Repository.TaskRepository;
import demo.microservicio_gestion_de_tareas_jdbc.DTO.JobDTO;
import demo.microservicio_gestion_de_tareas_jdbc.Exception.TaskNotFoundException;
import demo.microservicio_gestion_de_tareas_jdbc.JobType.JobType;
import demo.microservicio_gestion_de_tareas_jdbc.Model.Task;
import demo.microservicio_gestion_de_tareas_jdbc.Mappers.JobMapper;
import demo.microservicio_gestion_de_tareas_jdbc.Model.Job;

import java.util.UUID;

@Service
public class JobServiceImpl implements JobService {
    
    private final JobRepository repoJob;
    private final TaskRepository repoTask;
    private final JobMapper mapper;

    public JobServiceImpl(JobRepository repoJob, TaskRepository repoTask, JobMapper mapper){
        this.repoJob = repoJob;
        this.repoTask = repoTask;
        this.mapper = mapper;
    }

    @Override
    public JobDTO scheduleJob(UUID taskId, JobDTO jobDTO){
        if (jobDTO.getType() != JobType.DUE_DATE_REMINDER) throw new IllegalArgumentException("Este endpoint solamente permite programar recordatorios");
        
        Task task;

        try {
            task = repoTask.getTaskById(taskId);
        } catch (EmptyResultDataAccessException e) {
            throw new TaskNotFoundException("No se encontró la tarea con el id: " + taskId);
        }
        Job job = mapper.toEntity(jobDTO);
        job.setTaskId(task.getId());

        if (task.getDueDate() == null) throw new IllegalArgumentException("No se puede programar un recordatorio para una tarea sin fecha de vencimiento");

        if (job.getScheduledAt().isAfter(task.getDueDate())) throw new IllegalArgumentException("La fecha de programación del recordatorio no puede ser posterior a la fecha de vencimiento de la tarea");
        
        job.setId(UUID.randomUUID());

        return mapper.toDTO(repoJob.createJob(job));
    }

    @Override
    public JobDTO scheduleReport(JobDTO jobDTO) {

        if(jobDTO.getType() != JobType.COMPLETED_TASKS_REPORT) throw new IllegalArgumentException("El tipo de trabajo debe ser COMPLETED_TASKS_REPORT");
        
        Job job = mapper.toEntity(jobDTO);
        
        job.setId(UUID.randomUUID());

        return mapper.toDTO(repoJob.createJob(job));
    }
}
