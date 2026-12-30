package demo.microservicio_gestion_de_tareas_jdbc.Repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import demo.microservicio_gestion_de_tareas_jdbc.JobType.JobType;
import demo.microservicio_gestion_de_tareas_jdbc.Model.Job;
import org.springframework.jdbc.core.RowMapper;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.UUID;
import demo.microservicio_gestion_de_tareas_jdbc.JobStatus.JobStatus;
import java.util.List;
import java.util.Optional;

@Repository
public class JobRepository {
    
    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Job> jobRowMapper = (rs, rowNum) -> {
        Job job = new Job();

        job.setId(rs.getObject("id", UUID.class));
        job.setTaskId(rs.getObject("task_id", UUID.class));
        job.setType(JobType.valueOf(rs.getString("type")));
        job.setJobStatus(JobStatus.valueOf(rs.getString("job_status")));
        Timestamp scheduledAt = rs.getTimestamp("scheduled_at");
        Timestamp createdAt = rs.getTimestamp("created_at");
        Timestamp startedAt = rs.getTimestamp("started_at");
        Timestamp lockedUntil = rs.getTimestamp("locked_until");
        Timestamp nextAttemptAt = rs.getTimestamp("next_attempt_at");
        job.setAttempts(rs.getInt("attempts"));

        if(scheduledAt != null) job.setScheduledAt(scheduledAt.toLocalDateTime());
        if(createdAt != null) job.setCreatedAt(createdAt.toLocalDateTime());
        if(startedAt != null) job.setStartedAt(startedAt.toLocalDateTime());
        if(lockedUntil != null) job.setLockedUntil(lockedUntil.toLocalDateTime());
        if(nextAttemptAt != null) job.setNextAttemptAt(nextAttemptAt.toLocalDateTime());

        return job;
    };

    public JobRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public Job createJob(Job job){
        if (job.getCreatedAt() == null) job.setCreatedAt(LocalDateTime.now());
        String sql = "INSERT INTO jobs (id, task_id, type, job_status, scheduled_at, created_at, started_at, locked_until, next_attempt_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, job.getId(), job.getTaskId(), job.getType().name(), job.getJobStatus().name(), Timestamp.valueOf(job.getScheduledAt()), Timestamp.valueOf(job.getCreatedAt()), job.getStartedAt() != null ? Timestamp.valueOf(job.getStartedAt()) : null, job.getLockedUntil() != null ? Timestamp.valueOf(job.getLockedUntil()): null, job.getNextAttemptAt() != null ? Timestamp.valueOf(job.getNextAttemptAt()) : null);
        return job;
    }

    public List<Job> findPendingJobs(JobStatus jobStatus, LocalDateTime currentDate){
        String sql = "SELECT * FROM jobs WHERE job_status = ? AND scheduled_at <= ?";
        return jdbcTemplate.query(sql, jobRowMapper, jobStatus.name(), Timestamp.valueOf(currentDate));
    }

    public int claimJob(UUID id, JobStatus currentStatus, JobStatus newStatus, LocalDateTime startedAt, LocalDateTime lockedUntil){
        String sql = "UPDATE jobs SET job_status = ?, started_at = ?, locked_until = ?, attempts = COALESCE(attempts, 0) + 1 WHERE id = ? AND job_status = ?";
        return jdbcTemplate.update(sql, newStatus.name(), Timestamp.valueOf(startedAt), Timestamp.valueOf(lockedUntil), id, currentStatus.name());
    }

    public int completeJob(UUID id, JobStatus currentStatus, JobStatus newStatus){
        String sql = "UPDATE jobs SET job_status = ?, locked_until = null WHERE id = ? AND job_status = ?";
        return jdbcTemplate.update(sql, newStatus.name(), id, currentStatus.name());
    }

    public int failJob(UUID id, JobStatus currentStatus, JobStatus newStatus){
        String sql = "UPDATE jobs SET job_status = ?, locked_until = null WHERE id = ? AND job_status = ?";
        return jdbcTemplate.update(sql, newStatus.name(), id, currentStatus.name());
    }

    public int retryWaitJob(UUID id, JobStatus currentStatus, JobStatus newStatus, LocalDateTime nextAttemptAt){
       String sql = "UPDATE jobs SET job_status = ?, locked_until = null, next_attempt_at = ? WHERE id = ? AND job_status = ?";
       return jdbcTemplate.update(sql, newStatus.name(), Timestamp.valueOf(nextAttemptAt), id, currentStatus.name());
    }

    public int recoverJobAbandoned(UUID id, JobStatus currentStatus, JobStatus newStatus, LocalDateTime nextAttemptAt, LocalDateTime currentDate){
       Timestamp nextAttemptTimestamp = nextAttemptAt != null ? Timestamp.valueOf(nextAttemptAt) : null;
       String sql = "UPDATE jobs SET job_status = ?, locked_until = null, next_attempt_at = ? WHERE id = ? AND job_status = ? AND locked_until <= ?";
       return jdbcTemplate.update(sql, newStatus.name(), nextAttemptTimestamp, id, currentStatus.name(), Timestamp.valueOf(currentDate));
    }

    public List<Job> findJobsToRetry(JobStatus jobStatus, LocalDateTime currentDate){
        String sql = "SELECT * FROM jobs WHERE job_status = ? AND next_attempt_at <= ?";
        return jdbcTemplate.query(sql, jobRowMapper, jobStatus.name(), Timestamp.valueOf(currentDate));
    }

    public List<Job> findAbandonedJobs(JobStatus jobStatus, LocalDateTime currentDate){
        String sql = "SELECT * FROM jobs WHERE job_status = ? AND locked_until <= ?";
        return jdbcTemplate.query(sql, jobRowMapper, jobStatus.name(), Timestamp.valueOf(currentDate));
    }

    public int markJobAsPending(UUID id, JobStatus currentStatus){
        String sql = "UPDATE jobs SET job_status = ?, next_attempt_at = null WHERE id = ? AND job_status = ?";
        return jdbcTemplate.update(sql, JobStatus.PENDING.name(), id, currentStatus.name());
    }

    public Optional<Job> findById(UUID id){
        String sql = "SELECT * FROM jobs WHERE id = ?";
        List<Job> jobs = jdbcTemplate.query(sql, jobRowMapper, id);
        return jobs.stream().findFirst();
    }
}
