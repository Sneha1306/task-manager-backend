package com.task_manager_api.demo.repository;

import com.task_manager_api.demo.entity.Task;
import com.task_manager_api.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskListRepository extends JpaRepository<Task, Long> {
    List<Task> findByUser(User user);
}
