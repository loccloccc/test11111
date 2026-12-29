package com.example.taskapi.dto;

import com.example.taskapi.model.TaskPriority;
import com.example.taskapi.model.TaskStatus;

import java.time.LocalDateTime;

/** Dữ liệu công việc trả về cho client. */
public record TaskResponse(
        Long id,
        String title,
        String description,
        TaskStatus status,
        TaskPriority priority,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
