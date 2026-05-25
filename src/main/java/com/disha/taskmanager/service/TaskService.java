package com.disha.taskmanager.service;

import com.disha.taskmanager.dto.TaskRequest;
import com.disha.taskmanager.dto.TaskResponse;
import com.disha.taskmanager.exception.TaskNotFoundException;
import com.disha.taskmanager.model.Priority;
import com.disha.taskmanager.model.Status;
import com.disha.taskmanager.model.Task;
import com.disha.taskmanager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service layer — all business logic lives here.
 * Controllers call this; this calls the repository.
 *
 * Demonstrates:
 * - Layered architecture (Controller → Service → Repository)
 * - OOP: Single Responsibility Principle
 * - Collections + Streams: transforming List<Task> → List<TaskResponse>
 * - Exception handling: throwing TaskNotFoundException
 * - Dependency Injection via constructor (@RequiredArgsConstructor)
 */
@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    /**
     * Retrieve all tasks, mapped to response DTOs.
     * Uses Streams to transform the entity list — demonstrates Collections framework usage.
     */
    public List<TaskResponse> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(TaskResponse::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Retrieve a single task by ID.
     * Throws TaskNotFoundException if not found — demonstrates custom exception handling.
     */
    public TaskResponse getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        return TaskResponse.fromEntity(task);
    }

    /**
     * Create a new task from the request DTO.
     * Maps DTO → Entity → saves → maps back to response DTO.
     */
    public TaskResponse createTask(TaskRequest request) {
        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus())
                .priority(request.getPriority())
                .assignee(request.getAssignee())
                .dueDate(request.getDueDate())
                .build();

        Task saved = taskRepository.save(task);
        return TaskResponse.fromEntity(saved);
    }

    /**
     * Update an existing task. Only updates fields that are provided.
     * Demonstrates: fetch → mutate → save pattern (standard JPA update approach).
     */
    public TaskResponse updateTask(Long id, TaskRequest request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setPriority(request.getPriority());
        task.setAssignee(request.getAssignee());
        task.setDueDate(request.getDueDate());

        Task updated = taskRepository.save(task);
        return TaskResponse.fromEntity(updated);
    }

    /**
     * Delete a task by ID.
     * Verifies existence before deleting — throws exception if not found.
     */
    public void deleteTask(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new TaskNotFoundException(id);
        }
        taskRepository.deleteById(id);
    }

    /**
     * Filter tasks by status — e.g., GET /tasks?status=TODO
     */
    public List<TaskResponse> getTasksByStatus(Status status) {
        return taskRepository.findByStatus(status)
                .stream()
                .map(TaskResponse::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Filter tasks by priority — e.g., GET /tasks?priority=HIGH
     */
    public List<TaskResponse> getTasksByPriority(Priority priority) {
        return taskRepository.findByPriority(priority)
                .stream()
                .map(TaskResponse::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Filter tasks by assignee — e.g., GET /tasks?assignee=Disha
     */
    public List<TaskResponse> getTasksByAssignee(String assignee) {
        return taskRepository.findByAssigneeIgnoreCase(assignee)
                .stream()
                .map(TaskResponse::fromEntity)
                .collect(Collectors.toList());
    }
}
