package com.example.projectmanager.service;

import com.example.projectmanager.dto.TaskRequest;
import com.example.projectmanager.dto.TaskResponse;
import com.example.projectmanager.dto.TaskStatusUpdateRequest;
import com.example.projectmanager.exception.ResourceNotFoundException;
import com.example.projectmanager.model.Project;
import com.example.projectmanager.model.Task;
import com.example.projectmanager.model.TaskStatus;
import com.example.projectmanager.repository.ProjectRepository;
import com.example.projectmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;

    public TaskService(TaskRepository taskRepository, ProjectRepository projectRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
    }

    @Transactional
    public TaskResponse createTask(TaskRequest request) {
        Project project = projectRepository.findById(request.projectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + request.projectId()));
        
        Task task = new Task(request.title(), request.description(), request.status(), project);
        Task savedTask = taskRepository.save(task);
        
        return new TaskResponse(
                savedTask.getId(), 
                savedTask.getTitle(), 
                savedTask.getDescription(), 
                savedTask.getStatus(), 
                savedTask.getProject().getId()
        );
    }

    @Transactional
    public TaskResponse updateTask(Long id, TaskRequest request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        
        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setStatus(request.status());
        
        Task updated = taskRepository.save(task);
        return new TaskResponse(
                updated.getId(), 
                updated.getTitle(), 
                updated.getDescription(), 
                updated.getStatus(), 
                updated.getProject().getId()
        );
    }

    public TaskResponse getTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        
        return new TaskResponse(
                task.getId(), 
                task.getTitle(), 
                task.getDescription(), 
                task.getStatus(), 
                task.getProject().getId()
        );
    }

    @Transactional
    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        taskRepository.delete(task);
    }

    @Transactional
    public TaskResponse updateTaskStatus(Long id, TaskStatusUpdateRequest request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        
        task.setStatus(request.status());
        Task updated = taskRepository.save(task);
        
        return new TaskResponse(
                updated.getId(), 
                updated.getTitle(), 
                updated.getDescription(), 
                updated.getStatus(), 
                updated.getProject().getId()
        );
    }
}