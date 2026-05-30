package com.task_manager_api.demo.service;

import com.task_manager_api.demo.dto.TaskResponse;
import com.task_manager_api.demo.entity.Task;
import com.task_manager_api.demo.entity.User;
import com.task_manager_api.demo.repository.TaskListRepository;
import com.task_manager_api.demo.repository.TaskRepository;
import com.task_manager_api.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskListService {

    @Autowired
    TaskListRepository taskListRepository;

    @Autowired
    UserRepository userRepository;
    public List<TaskResponse> getTaskList() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User existing = userRepository.findByEmail(email);

        if (existing != null) {

            List<Task> tasks = taskListRepository.findByUser(existing);

            List<TaskResponse> responseList = new ArrayList<>();

            for (Task task : tasks) {

                TaskResponse response = new TaskResponse();

                response.setId(task.getId());
                response.setTitle(task.getTitle());
                response.setDescription(task.getDescription());
                response.setStatus(task.getStatus());
                response.setCreatedAt(task.getCreatedAt());

                responseList.add(response);
            }

            return responseList;
        }

        return new ArrayList<>();

    }
}
