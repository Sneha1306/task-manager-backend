package com.task_manager_api.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.task_manager_api.demo.entity.Task;
public interface TaskRepository extends JpaRepository<Task,Long> {

}
