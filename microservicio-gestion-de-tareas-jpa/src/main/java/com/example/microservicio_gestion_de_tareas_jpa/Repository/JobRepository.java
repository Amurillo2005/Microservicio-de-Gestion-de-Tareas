package com.example.microservicio_gestion_de_tareas_jpa.Repository;

import com.example.microservicio_gestion_de_tareas_jpa.JobStatus.JobStatus;
import com.example.microservicio_gestion_de_tareas_jpa.Model.Job;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface JobRepository extends JpaRepository<Job, UUID> {
    List<Job> findByJobStatusAndScheduledAtLessThanEqual(JobStatus jobStatus, LocalDateTime localDateTime);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("""
        UPDATE Job j
        SET j.jobStatus = :newStatus,
            j.startedAt = :startedAt,
            j.lockedUntil = :lockedUntil,
            j.attempts = COALESCE(j.attempts, 0) + 1
        WHERE j.id = :id
        AND j.jobStatus = :currentStatus
    """)
    int claimJob(@Param("id") UUID id, @Param("currentStatus") JobStatus currentStatus, @Param("newStatus") JobStatus newStatus, @Param("startedAt") LocalDateTime startedAt, @Param("lockedUntil") LocalDateTime lockedUntil);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("""
        UPDATE Job j
        SET j.jobStatus = :newStatus,
            j.lockedUntil = null
        WHERE j.id = :id
        AND j.jobStatus = :currentStatus
    """)
    int completeJob(@Param("id") UUID id, @Param("currentStatus") JobStatus currentJobStatus, @Param("newStatus") JobStatus newStatus);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("""
        UPDATE Job j
        SET j.jobStatus = :newStatus,
            j.lockedUntil = null
        WHERE j.id = :id
        AND j.jobStatus = :currentStatus
    """)
    int failJob(@Param("id") UUID id, @Param("currentStatus") JobStatus currentJobStatus, @Param("newStatus") JobStatus newStatus);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("""
        UPDATE Job j
        SET j.jobStatus = :newStatus,
            j.lockedUntil = null,
            j.nextAttemptAt = :nextAttemptAt
        WHERE j.id = :id
        AND j.jobStatus = :currentStatus
    """)
    int retryWaitJob(@Param("id") UUID id, @Param("currentStatus") JobStatus currentJobStatus, @Param("newStatus") JobStatus newStatus, @Param("nextAttemptAt") LocalDateTime nextAttemptAt);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("""
        UPDATE Job j
        SET j.jobStatus = :newStatus,
            j.lockedUntil = null,
            j.nextAttemptAt = :nextAttemptAt
            WHERE j.id = :id
        AND j.jobStatus = :currentStatus
        AND j.lockedUntil <= :currentDate
    """)
    int recoverJobAbandoned(@Param("id") UUID id, @Param("currentStatus") JobStatus currentStatus, @Param("newStatus") JobStatus newJobStatus, @Param("nextAttemptAt") LocalDateTime nextAttemptAt, @Param("currentDate") LocalDateTime currentDate);

    List<Job> findByJobStatusAndNextAttemptAtLessThanEqual(JobStatus jobStatus, LocalDateTime localDateTime);

    List<Job> findByJobStatusAndLockedUntilLessThanEqual(JobStatus jobStatus, LocalDateTime localDateTime);
}