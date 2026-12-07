package com.example.microservicio_gestion_de_tareas_jpa.JobScheduler;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.example.microservicio_gestion_de_tareas_jpa.JobStatus.JobStatus;
import com.example.microservicio_gestion_de_tareas_jpa.Model.Job;
import com.example.microservicio_gestion_de_tareas_jpa.Producer.Producer;
import com.example.microservicio_gestion_de_tareas_jpa.Repository.JobRepository;
import com.example.microservicio_gestion_de_tareas_jpa.Service.JobWorkerService.*;

@Component 
public class JobScheduler {
    private final JobRepository jobRepository;
    private final Producer producer;
    private final JobWorkerService jobWorkerService;

    public JobScheduler(JobRepository jobRepository, Producer producer, JobWorkerService jobWorkerService){
        this.jobRepository = jobRepository;
        this.producer = producer;
        this.jobWorkerService = jobWorkerService;
    }

    @Transactional
    @Scheduled(fixedDelay = 10000)
    public void searchJobSheduledJobs(){
        LocalDateTime currentDate = LocalDateTime.now();
        List<Job> jobsScheduled = jobRepository.findByJobStatusAndScheduledAtLessThanEqual(JobStatus.SCHEDULED, currentDate);
        List<Job> jobsRetryWait = jobRepository.findByJobStatusAndNextAttemptAtLessThanEqual(JobStatus.RETRY_WAIT, currentDate);
        List<Job> jobsProcessing = jobRepository.findByJobStatusAndLockedUntilLessThanEqual(JobStatus.PROCESSING, currentDate);

        for (Job job : jobsScheduled) {
            producer.sendMessage(job.getId());
            job.setJobStatus(JobStatus.PENDING);
        }

        for (Job job : jobsProcessing) {
            int updatedRows = jobWorkerService.recoverJobAbandoned(job.getId());
            if (updatedRows == 1) {
                System.out.println("Trabajo recuperado: " + job.getId());
            }
        }

        for (Job job : jobsRetryWait) {
            producer.sendMessage(job.getId());
            job.setJobStatus(JobStatus.PENDING);
            job.setNextAttemptAt(null);
        }
    }
}
