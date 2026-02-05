package com.taskmanagement.task.service;

import org.springframework.beans.factory.annotation.Autowired;
import com.taskmanagement.task.entity.Task;
import com.taskmanagement.task.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class TaskService {

    
private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }


    public Task create(Task task){
        return taskRepository.save(task);
    }

    public List<Task> getTask(){
        return taskRepository.findAll();
    }


}