package com.disha.taskmanager.dto;

import com.disha.taskmanager.model.Priority;
import com.disha.taskmanager.model.Status;
import com.disha.taskmanager.model.Task;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Response DTO - what gets returned to the client.
 * Built from the Task entity via the static fromEntity() factory method.
 *
 * Demonstrates:
 * - Builder pattern for clean construction
 * - Static factory method (OOP design pattern)
 * - Separation of internal model from external API response
 */
@Data
@Builder
public class TaskResponse {

    private Long id;
    private String title;
    private String description;
    private Status status;
    private Priority priority;
    private String assignee;
    private LocalDate dueDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /**
     * Factory method: converts a Task entity to a TaskResponse.
     * Keeps mapping logic in one place.
     */
    public static TaskResponse fromEntity(Task task) {
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .priority(task.getPriority())
                .assignee(task.getAssignee())
                .dueDate(task.getDueDate())
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .build();
    }
}
