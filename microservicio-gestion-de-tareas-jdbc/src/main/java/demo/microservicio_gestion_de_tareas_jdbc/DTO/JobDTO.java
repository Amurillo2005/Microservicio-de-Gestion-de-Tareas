package demo.microservicio_gestion_de_tareas_jdbc.DTO;

import java.time.LocalDateTime;
import demo.microservicio_gestion_de_tareas_jdbc.JobType.JobType;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class JobDTO {
    
    private UUID id;

    private UUID taskId;

    @NotNull
    private JobType type;

    @NotNull
    @Future 
    private LocalDateTime scheduledAt;
}
