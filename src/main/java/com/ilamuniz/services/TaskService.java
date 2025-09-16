package com.ilamuniz.services;

import com.ilamuniz.domain.model.Task;
import com.ilamuniz.domain.repository.TaskRepository;
import com.ilamuniz.infrastructure.dtos.TaskRequest;
import com.ilamuniz.infrastructure.dtos.TaskResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class TaskService {

    @Inject
    TaskRepository taskRepository;

    public TaskResponse createTask(TaskRequest request) {
        Task task = new Task(request.getTitle(), request.getDescription());
        Task saved = taskRepository.save(task);
        return new TaskResponse(saved.getId(), saved.getTitle(), saved.getDescription(), saved.isCompleted());
    }

    public TaskResponse getTask(Long id) {
        Task t = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));
        return new TaskResponse(t.getId(), t.getTitle(), t.getDescription(), t.isCompleted());
    }

    public List<TaskResponse> listAllTasks() {
        return taskRepository.findAll().stream()
                .map(t -> new TaskResponse(t.getId(), t.getTitle(), t.getDescription(), t.isCompleted()))
                .collect(Collectors.toList());
    }

    public void deleteTask(Long id) {
        taskRepository.delete(id);
    }

    public TaskResponse markCompleted(Long id) {
        Task t = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada."));
        t.setCompleted(true);
        taskRepository.save(t);
        return new TaskResponse(t.getId(), t.getTitle(), t.getDescription(), t.isCompleted());
    }

}
