package com.task_manager_api.demo.controller;

import com.task_manager_api.demo.dto.AuthResponse;
import com.task_manager_api.demo.dto.TaskRequest;
import com.task_manager_api.demo.dto.TaskResponse;
import com.task_manager_api.demo.entity.Task;
import com.task_manager_api.demo.entity.User;
import com.task_manager_api.demo.service.AuthService;
import com.task_manager_api.demo.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/task")
@CrossOrigin(origins = "http://localhost:5173")
public class TaskController {

    @Autowired
    TaskService taskService;
    @PostMapping("/create")
    public TaskResponse create(@RequestBody TaskRequest task){
        return taskService.createTask(task);
    }

    @PutMapping("status/{id}")
    public TaskResponse updateStatus(
            @PathVariable Long id,
            @RequestBody String status
    ) {
        return taskService.updateStatus(id, status);
    }

    @PutMapping("edit/{id}")
    public TaskResponse updateTask(
            @PathVariable Long id,
            @RequestBody TaskRequest task
    ) {
        return taskService.updateTask(id, task);
    }

    @DeleteMapping("/delete/{id}")
    public boolean deleteTask(
            @PathVariable Long id
    ) {
        return taskService.deleteTask(id);
    }
}
