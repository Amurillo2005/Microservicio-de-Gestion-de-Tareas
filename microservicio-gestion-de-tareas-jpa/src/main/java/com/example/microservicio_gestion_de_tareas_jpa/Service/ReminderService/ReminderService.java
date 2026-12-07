package com.example.microservicio_gestion_de_tareas_jpa.Service.ReminderService;

import org.springframework.stereotype.Service;
import com.example.microservicio_gestion_de_tareas_jpa.DTO.TaskDTO;

@Service
public class ReminderService {
    
    public void executeReminder(TaskDTO task){
        System.out.println("------ RECORDATORIO ------");
        System.out.println("Id: " + task.getId());
        System.out.println("Titulo: " + task.getTitle());
        System.out.println("Descripcion: " + task.getDescription());
        System.out.println("Asignado a: " + task.getAssignedTo());
        System.out.println("Fecha de vencimiento: " + task.getDueDate());
    }
}
