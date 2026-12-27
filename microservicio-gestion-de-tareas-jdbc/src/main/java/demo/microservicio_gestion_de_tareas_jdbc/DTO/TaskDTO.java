package demo.microservicio_gestion_de_tareas_jdbc.DTO;

import java.time.LocalDateTime;
import demo.microservicio_gestion_de_tareas_jdbc.TaskStatus.TaskStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import demo.microservicio_gestion_de_tareas_jdbc.Validation.OnCreate;
import demo.microservicio_gestion_de_tareas_jdbc.Validation.OnUpdate;
import jakarta.validation.groups.Default;
import lombok.Getter;
import lombok.Setter;
import java.util.UUID;

@Getter
@Setter
public class TaskDTO {
    
    private UUID id;

    @NotBlank(groups = {OnCreate.class, OnUpdate.class})
    @Size(groups = {Default.class, OnCreate.class, OnUpdate.class}, max = 100)
    private String title;

    @Size(max = 255)
    private String description;

    private TaskStatus status;

    @Size(max = 100)
    private String assignedTo;

    @Email
    @Size(max = 255)
    private String assignedEmail;

    private LocalDateTime dueDate;
}
