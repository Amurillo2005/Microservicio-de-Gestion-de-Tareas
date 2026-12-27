package demo.microservicio_gestion_de_tareas_jdbc.Services.TaskService;


import demo.microservicio_gestion_de_tareas_jdbc.DTO.TaskDTO;
import demo.microservicio_gestion_de_tareas_jdbc.TaskStatus.TaskStatus;
import java.util.UUID;
import java.util.List;

public interface TaskService {
    
    TaskDTO createTask(TaskDTO taskDTO);
    List<TaskDTO> getAllTasks();
    TaskDTO getTaskById(UUID id);
    TaskDTO updateTask(UUID id, TaskDTO taskDTO);
    TaskDTO updateTaskPartial(UUID id, TaskDTO taskDTO);
    List<TaskDTO> getTasksByStatus(TaskStatus status);
    void deleteTask(UUID id);
}
