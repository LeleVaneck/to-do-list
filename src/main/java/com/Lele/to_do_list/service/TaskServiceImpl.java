package com.Lele.to_do_list.service;

import com.Lele.to_do_list.exception.EntityNotFoundException;
import com.Lele.to_do_list.exception.UniqueConstraintViolationException;
import com.Lele.to_do_list.mapper.TaskMapper;
import com.Lele.to_do_list.model.Task;
import com.Lele.to_do_list.model.TaskStatus;
import com.Lele.to_do_list.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.Lele.to_do_list.validation.ValidationMessages.TASK_NOT_FOUND;
import static com.Lele.to_do_list.validation.ValidationMessages.VALUE_UNIQUENESS;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
    public final Sort DEFAULT_SORT = Sort.by(Sort.Order.asc(Task.Fields.updatedAt));
    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    @Override
    public Task createTask(Task task) {
        if (taskRepository.existsByTitle(task.getTitle())) {
            throw new UniqueConstraintViolationException(VALUE_UNIQUENESS, Task.Fields.title);
        }
        return taskRepository.save(task);
    }

    @Override
    public Task getTaskById(Long id) {
        return taskRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(TASK_NOT_FOUND));
    }

    @Override
    public List<Task> getTasksByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status);
    }

    @Override
    public Task updateTask(Long id, Task task) {
        Task target = getTaskById(id);
        if (taskRepository.existsByTitleIgnoreCaseAndIdNot(task.getTitle(), id)) {
            throw new UniqueConstraintViolationException(VALUE_UNIQUENESS, Task.Fields.title);
        }
        return taskRepository.save(taskMapper.update(task, target));
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll(DEFAULT_SORT);
    }

    @Override
    public Page<Task> getPaginatedTasks(Pageable pageable) {
        pageable = pageable.getSort().isUnsorted() ?
                PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), DEFAULT_SORT) : pageable;
        return taskRepository.findAll(pageable);
    }

    @Override
    public void deleteTask(Long id) {
        Task target = getTaskById(id);
        taskRepository.delete(target);
    }
}
