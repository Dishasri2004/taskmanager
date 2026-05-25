package com.disha.taskmanager.controller;

import com.disha.taskmanager.dto.TaskRequest;
import com.disha.taskmanager.dto.TaskResponse;
import com.disha.taskmanager.model.Priority;
import com.disha.taskmanager.model.Status;
import com.disha.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller — handles incoming HTTP requests and delegates to TaskService.
 *
 * API Endpoints:
 *   GET    /api/tasks                          - Get all tasks
 *   GET    /api/tasks/{id}                     - Get task by ID
 *   GET    /api/tasks?status=TODO              - Filter by status
 *   GET    /api/tasks?priority=HIGH            - Filter by priority
 *   GET    /api/tasks?assignee=Disha           - Filter by assignee
 *   POST   /api/tasks                          - Create new task
 *   PUT    /api/tasks/{id}                     - Update task
 *   DELETE /api/tasks/{id}                     - Delete task
 *
 * Demonstrates:
 * - RESTful API design (AutoRABIT core requirement)
 * - @Valid annotation triggers bean validation before handler runs
 * - Proper HTTP status codes (201 Created, 204 No Content, 404, etc.)
 * - Clean separation: controller only routes, never contains business logic
 */
@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    /**
     * GET /api/tasks
     * Supports optional query params: status, priority, assignee
     * Returns all tasks if no filter is provided.
     */
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getTasks(
            @RequestParam(required = false) Status status,
            @RequestParam(required = false) Priority priority,
            @RequestParam(required = false) String assignee) {

        List<TaskResponse> tasks;

        if (status != null) {
            tasks = taskService.getTasksByStatus(status);
        } else if (priority != null) {
            tasks = taskService.getTasksByPriority(priority);
        } else if (assignee != null && !assignee.isBlank()) {
            tasks = taskService.getTasksByAssignee(assignee);
        } else {
            tasks = taskService.getAllTasks();
        }

        return ResponseEntity.ok(tasks);
    }

    /**
     * GET /api/tasks/{id}
     * Returns 404 if task not found (handled by GlobalExceptionHandler).
     */
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTaskById(id));
    }

    /**
     * POST /api/tasks
     * @Valid triggers validation on TaskRequest fields before this method runs.
     * Returns 201 Created with the new task in the response body.
     */
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest request) {
        TaskResponse created = taskService.createTask(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * PUT /api/tasks/{id}
     * Replaces the entire task. Returns 404 if task not found.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequest request) {
        return ResponseEntity.ok(taskService.updateTask(id, request));
    }

    /**
     * DELETE /api/tasks/{id}
     * Returns 204 No Content on success. Returns 404 if task not found.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
