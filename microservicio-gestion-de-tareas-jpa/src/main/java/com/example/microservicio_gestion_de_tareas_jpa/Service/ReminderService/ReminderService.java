package com.example.microservicio_gestion_de_tareas_jpa.Service.ReminderService;

import org.springframework.stereotype.Service;
import com.example.microservicio_gestion_de_tareas_jpa.DTO.TaskDTO;
import com.example.microservicio_gestion_de_tareas_jpa.Service.EmailService.EmailService;

@Service
public class ReminderService {

    private final EmailService emailService;
    
    public ReminderService(EmailService emailService) {
        this.emailService = emailService;
    }

    public void executeReminder(TaskDTO task){
        if (task.getAssignedEmail() == null || task.getAssignedEmail().isBlank()) {
            throw new IllegalArgumentException("La tarea no tiene un correo electrónico asignado");
        }

        String subject = "Recordatorio de vencimiento: " + task.getTitle();

        String text = """
            Hola %s,

            Te recordamos que tienes una tarea pendiente de completar.

            Tarea: %s
            Descripción: %s
            Fecha de vencimiento: %s

            Por favor, recuerda completarla antes de su fecha de vencimiento.
            """.formatted(
                task.getAssignedTo(),
                task.getTitle(),
                task.getDescription(),
                task.getDueDate()
            );
        
        emailService.sendEmail(task.getAssignedEmail(), subject, text);
    }
}
