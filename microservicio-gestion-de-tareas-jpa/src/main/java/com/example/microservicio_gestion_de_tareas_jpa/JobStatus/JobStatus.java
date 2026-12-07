package com.example.microservicio_gestion_de_tareas_jpa.JobStatus;

public enum JobStatus {
    SCHEDULED,
    PENDING,
    PROCESSING,
    COMPLETED,
    FAILED,
    RETRY_WAIT
}
