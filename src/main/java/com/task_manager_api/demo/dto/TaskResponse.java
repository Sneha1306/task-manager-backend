package com.task_manager_api.demo.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskResponse {

    private Long id;

    private String title;

    private String description;

    private String status;

    private LocalDateTime createdAt;
}