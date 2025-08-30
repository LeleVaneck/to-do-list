package com.Lele.to_do_list.repository;

import com.Lele.to_do_list.model.Task;
import com.Lele.to_do_list.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    boolean existsByTitle(String title);
    boolean existsByTitleIgnoreCaseAndIdNot(String title, Long id);
    List<Task> findByStatus(TaskStatus status);
}
