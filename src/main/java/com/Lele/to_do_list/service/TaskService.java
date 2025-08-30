package com.Lele.to_do_list.service;

import com.Lele.to_do_list.model.Task;
import com.Lele.to_do_list.model.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TaskService {
    Task createTask(Task task);
    Task getTaskById(Long id);

    List<Task> getTasksByStatus(TaskStatus status);

    Task updateTask(Long id, Task task);
    List<Task> getAllTasks();
    Page<Task> getPaginatedTasks(Pageable pageable);
    void deleteTask(Long id);

}
