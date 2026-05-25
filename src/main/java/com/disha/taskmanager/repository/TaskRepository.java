package com.disha.taskmanager.repository;

import com.disha.taskmanager.model.Priority;
import com.disha.taskmanager.model.Status;
import com.disha.taskmanager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository layer — handles all database operations.
 *
 * Spring Data JPA auto-implements these methods from method names.
 * Demonstrates:
 * - Interface-based programming (OOP principle)
 * - Collections: methods return List<Task>
 * - Query derivation from method names (Spring convention)
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Find all tasks by status — e.g., all TODO tasks
    List<Task> findByStatus(Status status);

    // Find all tasks by priority — e.g., all HIGH priority tasks
    List<Task> findByPriority(Priority priority);

    // Find tasks assigned to a specific person
    List<Task> findByAssigneeIgnoreCase(String assignee);

    // Filter by both status and priority
    List<Task> findByStatusAndPriority(Status status, Priority priority);
}
