package com.task_manager_api.demo.service;

import com.task_manager_api.demo.dto.TaskRequest;
import com.task_manager_api.demo.dto.TaskResponse;
import com.task_manager_api.demo.entity.Task;
import com.task_manager_api.demo.entity.User;
import com.task_manager_api.demo.repository.TaskRepository;
import com.task_manager_api.demo.repository.UserRepository;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.View;

@Service
public class TaskService {
   @Autowired
   UserRepository userRepository;

   @Autowired
    TaskRepository taskRepository;
    @Autowired
    private View error;

    public TaskResponse createTask(TaskRequest task){
        Task taskEntity = new Task();
        TaskResponse response = new TaskResponse();
        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User existing = userRepository.findByEmail(email);

        if(existing != null){
            taskEntity.setTitle(task.getTitle());
            taskEntity.setDescription(task.getDescription());
            taskEntity.setStatus("New");
            taskEntity.setUser(existing);

            Task savedTask = taskRepository.save(taskEntity);

            response.setId(savedTask.getId());
            response.setTitle(savedTask.getTitle());
            response.setDescription(savedTask.getDescription());
            response.setStatus(savedTask.getStatus());
            response.setCreatedAt(savedTask.getCreatedAt());

            return response;


        }

        else{
            throw new RuntimeException("User not found");
        }



    }

    public TaskResponse updateStatus(Long id, String status){
        TaskResponse response = new TaskResponse();
        Task currTask = taskRepository
                .findById(id)
                .orElseThrow();

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User existing = userRepository.findByEmail(email);



            if(existing.getEmail().equals(currTask.getUser().getEmail()) ){
                currTask.setStatus(status);

                Task savedTask = taskRepository.save(currTask);

                response.setId(savedTask.getId());
                response.setTitle(savedTask.getTitle());
                response.setDescription(savedTask.getDescription());
                response.setStatus(savedTask.getStatus());
                response.setCreatedAt(savedTask.getCreatedAt());


        }
            else{
                throw new RuntimeException("You are not authorized to update this task");
            }
            return response;
    }

    public TaskResponse updateTask(Long id , TaskRequest task){
        TaskResponse response = new TaskResponse();
        Task currTask = taskRepository
                .findById(id)
                .orElseThrow();

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User existing = userRepository.findByEmail(email);



        if(existing.getEmail().equals(currTask.getUser().getEmail()) ) {
            currTask.setTitle(task.title);
            currTask.setDescription(task.description);

            Task savedTask = taskRepository.save(currTask);

            response.setId(savedTask.getId());
            response.setTitle(savedTask.getTitle());
            response.setDescription(savedTask.getDescription());
            response.setStatus(savedTask.getStatus());
            response.setCreatedAt(savedTask.getCreatedAt());
        }
        else{
            throw new RuntimeException("You are not authorized to update this task");
        }

        return response;
    }

    public boolean deleteTask(Long id){
        boolean deleted = false;
        Task currTask = taskRepository
                .findById(id)
                .orElseThrow();

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User existing = userRepository.findByEmail(email);

        System.out.println("Logged in user: " + existing.getEmail());
        System.out.println("Task owner: " + currTask.getUser().getEmail());

        if(existing.getEmail().equals(currTask.getUser().getEmail()) ){


            taskRepository.deleteById(id);
            deleted = true;


        }
        else{
            throw new RuntimeException("You are not authorized to delete this task");
        }
        return deleted;
    }
}
