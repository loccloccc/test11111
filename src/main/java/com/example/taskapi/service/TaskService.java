package com.example.taskapi.service;

import com.example.taskapi.dto.TaskRequest;
import com.example.taskapi.dto.TaskResponse;
import com.example.taskapi.model.TaskStatus;

import java.util.List;

/** Khai báo nghiệp vụ quản lý công việc. */
public interface TaskService {
    TaskResponse create(TaskRequest request);
    List<TaskResponse> getAll();
    TaskResponse getById(Long id);
    TaskResponse update(Long id, TaskRequest request);
    void delete(Long id);
    List<TaskResponse> search(String keyword);
    List<TaskResponse> getByStatus(TaskStatus status);
}
