CREATE TABLE IF NOT EXISTS task (
    id UUID PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    assigned_to VARCHAR(100),
    assigned_email VARCHAR(255),
    due_date TIMESTAMP
);

CREATE TABLE IF NOT EXISTS jobs (
    id UUID PRIMARY KEY,
    task_id UUID,
    type VARCHAR(50) NOT NULL,
    job_status VARCHAR(30) NOT NULL DEFAULT 'SCHEDULED',
    scheduled_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    started_at TIMESTAMP,
    locked_until TIMESTAMP,
    attempts INTEGER DEFAULT 0,
    next_attempt_at TIMESTAMP,

    CONSTRAINT fk_jobs_task FOREIGN KEY (task_id) REFERENCES task(id)
);