package com.ilamuniz.domain.repository;

import com.ilamuniz.domain.model.Task;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    Task save(Task task);
    Optional<Task> findById(Long id);
    List<Task> findAll();
    List<Task> findByCompleted(boolean completed);
    void delete(Long id);
}
