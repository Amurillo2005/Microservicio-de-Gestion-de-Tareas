package com.example.microservicio_gestion_de_tareas_jpa.Service.ReportService;

import org.springframework.stereotype.Service;

import com.example.microservicio_gestion_de_tareas_jpa.Service.Task.TaskService;
import com.example.microservicio_gestion_de_tareas_jpa.TaskStatus.TaskStatus;
import java.util.List;
import com.example.microservicio_gestion_de_tareas_jpa.DTO.TaskDTO;
import java.time.LocalDateTime;

@Service
public class ReportService {

    private final TaskService taskService;

    public ReportService(TaskService taskService){
        this.taskService = taskService;

    }

    public void executeReport(){

        LocalDateTime fechaGeneracion = LocalDateTime.now();
        System.out.println("------ REPORTE DE TAREAS COMPLETADAS ------");
        List<TaskDTO> completedTasks =taskService.getTasksByStatus(TaskStatus.COMPLETED);
        System.out.println("Fecha de generacion del reporte: " + fechaGeneracion);
        System.out.println("Total de tareas completadas: " + completedTasks.size());

        if(completedTasks.isEmpty()){
            System.out.println("No hay tareas completadas");
            return;
        }

        for(TaskDTO task : completedTasks){
            System.out.println("Id: " + task.getId());
            System.out.println("Titulo: " + task.getTitle());
            System.out.println("Descripcion: " + task.getDescription());
            System.out.println("Estado: " + task.getStatus());
            System.out.println("Asignado a: " + task.getAssignedTo());
            System.out.println("Fecha de vencimiento: " + task.getDueDate());
        }
    }
}
