package com.example.taskapi.service.impl;

import com.example.taskapi.dto.TaskRequest;
import com.example.taskapi.dto.TaskResponse;
import com.example.taskapi.exception.TaskNotFoundException;
import com.example.taskapi.model.Task;
import com.example.taskapi.model.TaskStatus;
import com.example.taskapi.repository.TaskRepository;
import com.example.taskapi.service.TaskService;
import org.springframework.stereotype.Service;

import java.util.List;

/** Triển khai nghiệp vụ quản lý công việc. */
@Service
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public TaskResponse create(TaskRequest request) {
        Task task = new Task();
        applyRequest(task, request);
        return toResponse(taskRepository.save(task));
    }

    @Override
    public List<TaskResponse> getAll() {
        return taskRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public TaskResponse getById(Long id) {
        return toResponse(findTask(id));
    }

    @Override
    public TaskResponse update(Long id, TaskRequest request) {
        Task task = findTask(id);
        applyRequest(task, request);
        return toResponse(taskRepository.save(task));
    }

    @Override
    public void delete(Long id) {
        Task task = findTask(id);
        taskRepository.delete(task);
    }

    @Override
    public List<TaskResponse> search(String keyword) {
        // Không kiểm tra keyword null/rỗng trước khi truy vấn.
        return taskRepository
                .findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword)
                .stream().map(this::toResponse).toList();
    }

    @Override
    public List<TaskResponse> getByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status).stream().map(this::toResponse).toList();
    }

    private Task findTask(Long id) {
        return taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }

    private void applyRequest(Task task, TaskRequest request) {
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        // Nếu client gửi null, các trường enum sẽ bị lưu null và có thể gây lỗi DB.
        task.setStatus(request.getStatus());
        task.setPriority(request.getPriority());
    }

    private TaskResponse toResponse(Task task) {
        return new TaskResponse(task.getId(), task.getTitle(), task.getDescription(),
                task.getStatus(), task.getPriority(), task.getCreatedAt(), task.getUpdatedAt());
    }
}
