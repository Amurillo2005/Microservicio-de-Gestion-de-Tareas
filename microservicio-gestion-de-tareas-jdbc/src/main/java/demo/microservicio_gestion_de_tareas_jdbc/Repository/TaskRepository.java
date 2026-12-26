package demo.microservicio_gestion_de_tareas_jdbc.Repository;

import org.springframework.jdbc.core.JdbcTemplate;

import demo.microservicio_gestion_de_tareas_jdbc.TaskStatus.TaskStatus;
import demo.microservicio_gestion_de_tareas_jdbc.Model.Task;
import org.springframework.jdbc.core.RowMapper;
import java.util.UUID;
import java.sql.Timestamp;

public class TaskRepository {
    
    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Task> taskRowMapper = (rs, rowNum) -> {
        Task task = new Task();

        task.setId(rs.getObject("id", UUID.class));
        task.setTitle(rs.getString("title"));
        task.setDescription(rs.getString("description"));
        task.setStatus(TaskStatus.valueOf(rs.getString("status")));
        task.setAssignedTo(rs.getString("assigned_to"));
        task.setAssignedEmail(rs.getString("assigned_email"));

        Timestamp dueDate = rs.getTimestamp("due_date");

        if (dueDate != null) {
            task.setDueDate(dueDate.toLocalDateTime());
        }

        return task;
    };

    public TaskRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public Task save(Task task){
        String sql = "INSERT INTO task (id, title, description, status, assigned_to, assigned_email, due_date) VALUES (?, ?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, task.getId(), task.getTitle(), task.getDescription(), task.getStatus().name(), task.getAssignedTo(), task.getAssignedEmail(), task.getDueDate() != null ? Timestamp.valueOf(task.getDueDate()) : null);

        return task;
    }

}
