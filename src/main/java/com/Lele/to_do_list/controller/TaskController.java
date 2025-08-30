package com.Lele.to_do_list.controller;

import com.Lele.to_do_list.dto.TaskRequestDto;
import com.Lele.to_do_list.dto.TaskResponseDto;
import com.Lele.to_do_list.mapper.TaskMapper;
import com.Lele.to_do_list.model.TaskStatus;
import com.Lele.to_do_list.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequiredArgsConstructor
@RequestMapping("api/tasks")
public class TaskController {
    private final TaskService taskService;
    private final TaskMapper taskMapper;

    @PostMapping
    public ResponseEntity<TaskResponseDto> createTask(@RequestBody @Valid TaskRequestDto taskRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(taskMapper.toDto(
                taskService.createTask(taskMapper.toEntity(taskRequestDto))));
    }

    @GetMapping("/all")
    public ResponseEntity<List<TaskResponseDto>> getAllTasks() {
        return ResponseEntity.ok(taskMapper.toDtoList(taskService.getAllTasks()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDto> getTaskById(@PathVariable Long id) {
        return ResponseEntity.ok(taskMapper.toDto(taskService.getTaskById(id)));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<TaskResponseDto>> getTasksByStatus(@PathVariable TaskStatus status) {
        return ResponseEntity.ok(taskMapper.toDtoList(taskService.getTasksByStatus(status)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDto> updateTask(@PathVariable Long id, @RequestBody @Valid TaskRequestDto taskRequestDto) {
        return ResponseEntity.status(HttpStatus.OK).body(taskMapper.toDto(taskService.updateTask(id, taskMapper.toEntity(taskRequestDto))));
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> deleteTaskById(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
