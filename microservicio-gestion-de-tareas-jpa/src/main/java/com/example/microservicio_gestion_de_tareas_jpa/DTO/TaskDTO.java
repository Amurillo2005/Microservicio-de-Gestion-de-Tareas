package com.example.microservicio_gestion_de_tareas_jpa.DTO;

import java.time.LocalDateTime;
import java.util.UUID;
import com.example.microservicio_gestion_de_tareas_jpa.TaskStatus.TaskStatus;
import com.example.microservicio_gestion_de_tareas_jpa.Validation.OnCreate;
import com.example.microservicio_gestion_de_tareas_jpa.Validation.OnUpdate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.groups.Default;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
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
