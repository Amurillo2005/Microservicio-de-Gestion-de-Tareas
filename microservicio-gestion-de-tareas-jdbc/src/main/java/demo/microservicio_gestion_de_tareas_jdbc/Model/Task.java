package demo.microservicio_gestion_de_tareas_jdbc.Model;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import demo.microservicio_gestion_de_tareas_jdbc.TaskStatus.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Task {
    
    private UUID id;

    @NotBlank
    @Size (max = 100)
    private String title;

    @Size (max = 255)
    private String description;

    @NotNull 
    private TaskStatus status = TaskStatus.PENDING;

    @Size(max = 100)
    private String assignedTo;

    @Email
    @Size(max = 255)
    private String assignedEmail;

    private LocalDateTime dueDate;
}
