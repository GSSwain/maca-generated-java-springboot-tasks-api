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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private ProjectRepository projectRepository;

    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService(taskRepository, projectRepository);
    }

    @Test
    void createTask_ShouldReturnTaskResponse() {
        // Arrange
        TaskRequest request = new TaskRequest("Title", "Desc", TaskStatus.TODO, 1L);
        Project project = new Project("Project", "Desc");
        project.setId(1L);

        when(projectRepository.findById(1L)).thenReturn(Optional.of(project));
        Task task = new Task("Title", "Desc", TaskStatus.TODO, project);
        task.setId(10L);
        when(taskRepository.save(any(Task.class))).thenReturn(task);

        // Act
        TaskResponse response = taskService.createTask(request);

        // Assert
        assertNotNull(response);
        assertEquals(10L, response.id());
        assertEquals(1L, response.projectId());
        verify(taskRepository).save(any(Task.class));
    }

    @Test
    void updateTask_ShouldUpdateFields() {
        // Arrange
        Long taskId = 10L;
        TaskRequest request = new TaskRequest("New Title", "New Desc", TaskStatus.IN_PROGRESS, 1L);
        Task task = new Task("Old Title", "Old Desc", TaskStatus.TODO, new Project("P", "D"));
        task.setId(taskId);

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));
        when(taskRepository.save(any(Task.class))).thenReturn(task);

        // Act
        TaskResponse response = taskService.updateTask(taskId, request);

        // Assert
        assertEquals("New Title", response.title());
        assertEquals(TaskStatus.IN_PROGRESS, response.status());
        verify(taskRepository).save(task);
    }

    @Test
    void getTask_ShouldReturnTaskResponse() {
        // Arrange
        Long taskId = 10L;
        Task task = new Task("Title", "Desc", TaskStatus.TODO, new Project("P", "D"));
        task.setId(taskId);

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));

        // Act
        TaskResponse response = taskService.getTask(taskId);

        // Assert
        assertNotNull(response);
        assertEquals(taskId, response.id());
    }

    @Test
    void deleteTask_ShouldCallRepositoryDelete() {
        // Arrange
        Long taskId = 10L;
        Task task = new Task("Title", "Desc", TaskStatus.TODO, new Project("P", "D"));
        task.setId(taskId);

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));

        // Act
        taskService.deleteTask(taskId);

        // Assert
        verify(taskRepository).delete(task);
    }

    @Test
    void updateTaskStatus_ShouldUpdateStatus() {
        // Arrange
        Long taskId = 10L;
        Task task = new Task("Title", "Desc", TaskStatus.TODO, new Project("P", "D"));
        task.setId(taskId);

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));
        when(taskRepository.save(any(Task.class))).thenReturn(task);

        TaskStatusUpdateRequest statusUpdate = new TaskStatusUpdateRequest(TaskStatus.DONE);

        // Act
        TaskResponse response = taskService.updateTaskStatus(taskId, statusUpdate);

        // Assert
        assertEquals(TaskStatus.DONE, response.status());
        verify(taskRepository).save(task);
    }

    @Test
    void deleteTask_ShouldThrowException_WhenNotFound() {
        // Arrange
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> taskService.deleteTask(99L));
    }
}