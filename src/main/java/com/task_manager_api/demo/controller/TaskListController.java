package com.task_manager_api.demo.controller;

import com.task_manager_api.demo.dto.TaskResponse;
import com.task_manager_api.demo.service.TaskListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
@CrossOrigin(origins = "http://localhost:5173")
public class TaskListController {

    @Autowired
    TaskListService taskListService;
    @GetMapping("/list")
    public List<TaskResponse> list(){
        return taskListService.getTaskList();
    }
}

