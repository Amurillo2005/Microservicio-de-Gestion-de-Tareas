package com.example.microservicio_gestion_de_tareas_jpa.JobWorker;

import java.util.Optional;
import java.util.UUID;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.example.microservicio_gestion_de_tareas_jpa.DTO.TaskDTO;
import com.example.microservicio_gestion_de_tareas_jpa.JobType.JobType;
import com.example.microservicio_gestion_de_tareas_jpa.Model.Job;
import com.example.microservicio_gestion_de_tareas_jpa.Service.JobWorkerService.JobWorkerService;
import com.example.microservicio_gestion_de_tareas_jpa.Service.ReminderService.ReminderService;
import com.example.microservicio_gestion_de_tareas_jpa.Service.ReportService.ReportService;
import com.example.microservicio_gestion_de_tareas_jpa.Service.Task.TaskService;

@Component
public class JobWorker {

    private final JobWorkerService jobWorkerService;
    private final ReminderService reminderService;
    private final TaskService taskService;
    private final ReportService reportService;

    public JobWorker(JobWorkerService jobWorkerService, ReminderService reminderService, TaskService taskService, ReportService reportService){
        this.jobWorkerService = jobWorkerService;
        this.reminderService = reminderService;
        this.taskService = taskService;
        this.reportService = reportService;
    }

    @RabbitListener(queues = "jobs.queue")
    public void receiveMessage(String message){
        UUID jobId = UUID.fromString(message);
        Optional<Job> job = jobWorkerService.claimJob(jobId);

        if (job.isEmpty()) {
            return;
        }

        if (job.get().getType() == JobType.DUE_DATE_REMINDER) {
            try {
                TaskDTO task = taskService.getTaskById(job.get().getTaskId());
                reminderService.executeReminder(task);
                jobWorkerService.completeJob(jobId);
            } catch (Exception e) {
                jobWorkerService.handleJobFailure(jobId);
            }
        }else if (job.get().getType() == JobType.COMPLETED_TASKS_REPORT) {
            try {
                reportService.executeReport();
                jobWorkerService.completeJob(jobId);
            } catch (Exception e) {
                jobWorkerService.handleJobFailure(jobId);
            }
        }
    }
    
}
