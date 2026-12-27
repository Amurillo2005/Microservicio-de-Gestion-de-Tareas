package demo.microservicio_gestion_de_tareas_jdbc.Services.TaskService;

import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import demo.microservicio_gestion_de_tareas_jdbc.DTO.TaskDTO;
import demo.microservicio_gestion_de_tareas_jdbc.Exception.TaskNotFoundException;
import demo.microservicio_gestion_de_tareas_jdbc.Repository.TaskRepository;
import demo.microservicio_gestion_de_tareas_jdbc.TaskStatus.TaskStatus;
import demo.microservicio_gestion_de_tareas_jdbc.Mappers.TaskMapper;
import demo.microservicio_gestion_de_tareas_jdbc.Model.Task;
import org.springframework.dao.EmptyResultDataAccessException;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repo;
    private final TaskMapper mapper;

    public TaskServiceImpl(TaskRepository repo, TaskMapper mapper){
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public TaskDTO createTask(TaskDTO taskDTO) {
        Task task = mapper.toEntity(taskDTO);

        task.setId(UUID.randomUUID());

        return mapper.toDTO(repo.createTask(task));
    }

    @Override
    public List<TaskDTO> getAllTasks() {
        List<Task> tasks = repo.getAllTasks();
        return tasks.stream().map(mapper::toDTO).toList();
    }

    @Override
    public TaskDTO getTaskById(UUID id) {
        try {
            Task task = repo.getTaskById(id);
            return mapper.toDTO(task);
        } catch (EmptyResultDataAccessException e) {
            throw new TaskNotFoundException("No se encontró la tarea con id: " + id);
        }
    }

    @Override
    public TaskDTO updateTask(UUID id, TaskDTO taskDTO) {

        Task task = mapper.toEntity(taskDTO);

        if (taskDTO.getStatus() == null) task.setStatus(null);
    
        Task updatedTask = repo.updateTask(id, task);
        if (updatedTask == null) throw new TaskNotFoundException("No se encontró la tarea con id: " + id);

        return mapper.toDTO(updatedTask);
    }

    @Override
    public TaskDTO updateTaskPartial(UUID id, TaskDTO taskDTO) {
        Task task = mapper.toEntity(taskDTO);
        if (taskDTO.getStatus() == null) task.setStatus(null);

        Task updatedTask = repo.updateTaskPartial(id, task);
        if (updatedTask == null) throw new TaskNotFoundException("No se encontró la tarea con id: " + id);
        return mapper.toDTO(updatedTask);
    }

    @Override
    public List<TaskDTO> getTasksByStatus(TaskStatus status) {
        List<Task> tasks = repo.getTasksByStatus(status);
        return tasks.stream().map(mapper::toDTO).toList();
    }

    @Override
    public void deleteTask(UUID id) {
        int rowsAffected = repo.deleteTask(id);
        if (rowsAffected == 0) throw new TaskNotFoundException("No se encontró la tarea con id: " + id);
    }
    
}
