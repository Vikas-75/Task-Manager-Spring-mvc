package com.demo.dao;

import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import com.demo.models.Task;

public class TaskDAO {

    JdbcTemplate template;

    public void setTemplate(JdbcTemplate template) {
        this.template = template;
    }

    // Add task
    public int addTask(Task t) {
        String sql = "INSERT INTO tasks(title, description, status) VALUES(?, ?, 'active')";
        return template.update(sql, t.getTitle(), t.getDescription());
    }

    // Get only active tasks
    public List<Task> getActiveTasks() {
        return template.query("SELECT * FROM tasks WHERE status='active'",
            (rs, rowNum) -> {
                Task t = new Task();
                t.setId(rs.getInt("id"));
                t.setTitle(rs.getString("title"));
                t.setDescription(rs.getString("description"));
                t.setStatus(rs.getString("status"));
                return t;
            }
        );
    }

    // Mark task completed (instead of delete)
    public void completeTask(int id) {
        String sql = "UPDATE tasks SET status='completed' WHERE id=?";
        template.update(sql, id);
    }

    // Show completed task history
    public List<Task> getCompletedTasks() {
        return template.query("SELECT * FROM tasks WHERE status='completed'",
            (rs, rowNum) -> {
                Task t = new Task();
                t.setId(rs.getInt("id"));
                t.setTitle(rs.getString("title"));
                t.setDescription(rs.getString("description"));
                t.setStatus(rs.getString("status"));
                return t;
            }
        );
    }
}
