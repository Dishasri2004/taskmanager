package com.disha.taskmanager.dto;

import com.disha.taskmanager.model.Priority;
import com.disha.taskmanager.model.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

/**
 * Data Transfer Object for creating and updating tasks.
 *
 * Using a DTO (separate from the entity) is a best practice:
 * - Prevents over-posting attacks (client can't set createdAt, id, etc.)
 * - Decouples API contract from database schema
 * - Makes validation intent explicit
 */
@Data
public class TaskRequest {

    @NotBlank(message = "Title is required")
    @Size(min = 3, max = 100, message = "Title must be between 3 and 100 characters")
    private String title;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    @NotNull(message = "Status is required (TODO, IN_PROGRESS, DONE)")
    private Status status;

    @NotNull(message = "Priority is required (LOW, MEDIUM, HIGH)")
    private Priority priority;

    @Size(max = 100)
    private String assignee;

    private LocalDate dueDate;
}
