package com.example.microservicio_gestion_de_tareas_jpa.Service.JobWorkerService;

import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.microservicio_gestion_de_tareas_jpa.JobStatus.JobStatus;
import com.example.microservicio_gestion_de_tareas_jpa.Repository.JobRepository;
import java.util.Optional;
import com.example.microservicio_gestion_de_tareas_jpa.Model.Job;

@Service
public class JobWorkerService {

    private static final long LOCK_DURATION_MINUTES = 2;

    private final JobRepository jobRepository;

    public JobWorkerService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Transactional
    public Optional<Job> claimJob(UUID jobId) {

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime lockedUntil = now.plusMinutes(LOCK_DURATION_MINUTES);

        int updatedRows = jobRepository.claimJob(jobId, JobStatus.PENDING, JobStatus.PROCESSING, now, lockedUntil);

        if(updatedRows == 0) {
            return Optional.empty();
        }

        return jobRepository.findById(jobId);
    }

    @Transactional
    public boolean completeJob(UUID jobId) {
        
        int updatedRows = jobRepository.completeJob(jobId, JobStatus.PROCESSING, JobStatus.COMPLETED);

        return updatedRows == 1;
    }

    @Transactional
    public boolean failJob(UUID jobId) {
        
        int updatedRows = jobRepository.failJob(jobId, JobStatus.PROCESSING, JobStatus.FAILED);

        return updatedRows == 1;
    }

    @Transactional 
    public void handleJobFailure(UUID jobId){
        Job job = jobRepository.findById(jobId).orElseThrow(() -> new RuntimeException("Job no encontrado"));
        if (job.getAttempts() < 3) {
            LocalDateTime nextAttemptAt = LocalDateTime.now().plusMinutes(2);
            jobRepository.retryWaitJob(jobId, JobStatus.PROCESSING, JobStatus.RETRY_WAIT, nextAttemptAt);
        }else{
            jobRepository.failJob(jobId, JobStatus.PROCESSING, JobStatus.FAILED);
        }
    }

    @Transactional
    public int recoverJobAbandoned(UUID jobId){
        Job job = jobRepository.findById(jobId).orElseThrow(() -> new RuntimeException("Job no encontrado"));
        LocalDateTime now = LocalDateTime.now();
        int updatedRows = 0;
        if (job.getAttempts() < 3) {
            LocalDateTime nextAttemptAt = LocalDateTime.now().plusMinutes(2);
            updatedRows = jobRepository.recoverJobAbandoned(jobId, JobStatus.PROCESSING, JobStatus.RETRY_WAIT, nextAttemptAt, now);
        }else{
            updatedRows = jobRepository.recoverJobAbandoned(jobId, JobStatus.PROCESSING, JobStatus.FAILED, null, now);
        }

        return updatedRows;
    }
    
}

