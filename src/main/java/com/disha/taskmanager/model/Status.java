package com.disha.taskmanager.model;

/**
 * Represents the current lifecycle stage of a task.
 * Using an enum enforces valid state transitions and type safety.
 */
public enum Status {
    TODO,
    IN_PROGRESS,
    DONE
}
