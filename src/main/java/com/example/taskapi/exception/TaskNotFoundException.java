package com.example.taskapi.exception;

/** Ngoại lệ khi không tìm thấy công việc. */
public class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException(Long id) {
        super("Task not found with id: " + id);
    }
}
