package demo.microservicio_gestion_de_tareas_jdbc.Repository;

import org.springframework.jdbc.core.JdbcTemplate;

import demo.microservicio_gestion_de_tareas_jdbc.TaskStatus.TaskStatus;
import demo.microservicio_gestion_de_tareas_jdbc.Model.Task;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.UUID;
import java.sql.Timestamp;
import java.util.List;

@Repository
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

    public Task createTask(Task task){
        String sql = "INSERT INTO task (id, title, description, status, assigned_to, assigned_email, due_date) VALUES (?, ?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, task.getId(), task.getTitle(), task.getDescription(), task.getStatus().name(), task.getAssignedTo(), task.getAssignedEmail(), task.getDueDate() != null ? Timestamp.valueOf(task.getDueDate()) : null);

        return task;
    }

    public List<Task> getAllTasks(){
        String sql = "SELECT * FROM task";
        return jdbcTemplate.query(sql, taskRowMapper);
    }

    public Task getTaskById(UUID id){
        String sql = "SELECT * FROM task WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, taskRowMapper, id);
    }

    public Task updateTask(UUID id, Task task){
        String sql = "UPDATE task SET title = ?, description = ?, status = COALESCE(?, status), assigned_to = ?, assigned_email = ?, due_date = ? WHERE id = ?";
        return jdbcTemplate.update(sql, task.getTitle(), task.getDescription(), task.getStatus() != null ? task.getStatus().name() : null, task.getAssignedTo(), task.getAssignedEmail(), task.getDueDate() != null ? Timestamp.valueOf(task.getDueDate()) : null, id) > 0 ? getTaskById(id) : null;
    }

    public Task updateTaskPartial(UUID id, Task task){
        String sql = "UPDATE task SET title = COALESCE(?, title), description = COALESCE(?, description), status = COALESCE(?, status), assigned_to = COALESCE(?, assigned_to), assigned_email = COALESCE(?, assigned_email), due_date = COALESCE(?, due_date) WHERE id = ?";
        return jdbcTemplate.update(sql, task.getTitle(), task.getDescription(), task.getStatus() != null ? task.getStatus().name() : null, task.getAssignedTo(), task.getAssignedEmail(), task.getDueDate() != null ? Timestamp.valueOf(task.getDueDate()) : null, id) > 0 ? getTaskById(id) : null;
    }

    public List<Task> getTasksByStatus(TaskStatus status){
        String sql = "SELECT * FROM task WHERE status = ?";
        return jdbcTemplate.query(sql, taskRowMapper, status.name());
    }

    public int deleteTask(UUID id){
        String sql = "DELETE FROM task WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }

}
