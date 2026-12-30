package demo.microservicio_gestion_de_tareas_jdbc.JobScheduler;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import demo.microservicio_gestion_de_tareas_jdbc.JobStatus.JobStatus;
import demo.microservicio_gestion_de_tareas_jdbc.Model.Job;
import demo.microservicio_gestion_de_tareas_jdbc.Producer.Producer;
import demo.microservicio_gestion_de_tareas_jdbc.Repository.JobRepository;
import demo.microservicio_gestion_de_tareas_jdbc.Services.JobWorkerService.JobWorkerService;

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
        List<Job> jobsScheduled = jobRepository.findPendingJobs(JobStatus.SCHEDULED, currentDate);
        List<Job> jobsRetryWait = jobRepository.findJobsToRetry(JobStatus.RETRY_WAIT, currentDate);
        List<Job> jobsProcessing = jobRepository.findAbandonedJobs(JobStatus.PROCESSING, currentDate);

        for (Job job : jobsScheduled) {
            producer.sendMessage(job.getId());
            jobRepository.markJobAsPending(job.getId(), job.getJobStatus());
        }

        for (Job job : jobsProcessing) {
            int updatedRows = jobWorkerService.recoverJobAbandoned(job.getId());
            if (updatedRows == 1) {
                System.out.println("Trabajo recuperado: " + job.getId());
            }
        }

        for (Job job : jobsRetryWait) {
            producer.sendMessage(job.getId());
            jobRepository.markJobAsPending(job.getId(), job.getJobStatus());
        }
    }

}
