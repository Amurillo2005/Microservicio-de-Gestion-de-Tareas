package demo.microservicio_gestion_de_tareas_jdbc.Exception;

public class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException(String message) {
        super(message);
    }
    
}
