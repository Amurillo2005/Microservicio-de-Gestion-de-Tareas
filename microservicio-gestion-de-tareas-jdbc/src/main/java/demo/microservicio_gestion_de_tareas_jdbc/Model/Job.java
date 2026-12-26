package demo.microservicio_gestion_de_tareas_jdbc.Model;

import demo.microservicio_gestion_de_tareas_jdbc.JobStatus.JobStatus;
import demo.microservicio_gestion_de_tareas_jdbc.JobType.JobType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Job {
    
    private UUID id;

    private UUID taskId;

    private JobType type;

    private JobStatus jobStatus = JobStatus.SCHEDULED;

    private LocalDateTime scheduledAt;
    
    private LocalDateTime createdAt;

    private LocalDateTime startedAt;

    private LocalDateTime lockedUntil;

    private Integer attempts = 0;

    private LocalDateTime nextAttemptAt;
}
