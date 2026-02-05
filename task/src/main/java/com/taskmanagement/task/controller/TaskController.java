package com.taskmanagement.task.controller;

import com.taskmanagement.task.entity.Task;
import com.taskmanagement.task.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/task")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        Task savedTask = taskService.create(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTask);
    }

    @GetMapping("/getAllTasks")
    public ResponseEntity<List<Task>> getAllTask() {
        List<Task> tasks = taskService.getTask();
        return ResponseEntity.ok(tasks);
    }
}