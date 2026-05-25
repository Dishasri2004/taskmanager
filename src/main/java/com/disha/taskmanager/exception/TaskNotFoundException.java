package com.disha.taskmanager.exception;

/**
 * Thrown when a requested task is not found in the database.
 *
 * Extending RuntimeException means callers don't have to declare
 * it in throws clauses — standard practice for application exceptions.
 *
 * Demonstrates: Custom Exception Handling (explicit AutoRABIT requirement)
 */
public class TaskNotFoundException extends RuntimeException {

    private final Long taskId;

    public TaskNotFoundException(Long taskId) {
        super("Task not found with ID: " + taskId);
        this.taskId = taskId;
    }

    public Long getTaskId() {
        return taskId;
    }
}
