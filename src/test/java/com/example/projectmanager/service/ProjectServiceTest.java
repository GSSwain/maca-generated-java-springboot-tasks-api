package com.example.projectmanager.service;

import com.example.projectmanager.dto.ProjectRequest;
import com.example.projectmanager.dto.ProjectResponse;
import com.example.projectmanager.dto.ProjectSummaryResponse;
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

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjectServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private TaskRepository taskRepository;

    private ProjectService projectService;

    @BeforeEach
    void setUp() {
        projectService = new ProjectService(projectRepository, taskRepository);
    }

    @Test
    void createProject_ShouldReturnProjectResponse() {
        // Arrange
        ProjectRequest request = new ProjectRequest("Test Project", "Description");
        Project project = new Project("Test Project", "Description");
        project.setId(1L);

        when(projectRepository.save(any(Project.class))).thenReturn(project);

        // Act
        ProjectResponse response = projectService.createProject(request);

        // Assert
        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Test Project", response.name());
        verify(projectRepository, times(1)).save(any(Project.class));
    }

    @Test
    void getProject_ShouldThrowException_WhenNotFound() {
        // Arrange
        when(projectRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> projectService.getProject(1L));
    }

    @Test
    void getProjectSummary_ShouldReturnCorrectCounts() {
        // Arrange
        Long projectId = 1L;
        Project project = new Project("Test", "Desc");
        project.setId(projectId);

        when(projectRepository.findById(projectId)).thenReturn(Optional.of(project));

        Task t1 = new Task("T1", "D1", TaskStatus.TODO, project);
        Task t2 = new Task("T2", "D2", TaskStatus.DONE, project);
        Task t3 = new Task("T3", "D3", TaskStatus.IN_PROGRESS, project);

        when(taskRepository.findByProjectId(projectId)).thenReturn(List.of(t1, t2, t3));

        // Act
        ProjectSummaryResponse summary = projectService.getProjectSummary(projectId);

        // Assert
        assertEquals(1L, summary.todoCount());
        assertEquals(1L, summary.inProgressCount());
        assertEquals(1L, summary.doneCount());
    }

    @Test
    void updateProject_ShouldUpdateFields() {
        // Arrange
        Long id = 1L;
        ProjectRequest request = new ProjectRequest("New Name", "New Desc");
        Project project = new Project("Old Name", "Old Desc");
        project.setId(id);

        when(projectRepository.findById(id)).thenReturn(Optional.of(project));
        when(projectRepository.save(any(Project.class))).thenReturn(project);

        // Act
        ProjectResponse response = projectService.updateProject(id, request);

        // Assert
        assertEquals("New Name", response.name());
        assertEquals("New Desc", response.description());
        verify(projectRepository).save(project);
    }

    @Test
    void deleteProject_ShouldCallRepositoryDelete() {
        // Arrange
        Long id = 1L;
        Project project = new Project("Delete Me", "Desc");
        project.setId(id);

        when(projectRepository.findById(id)).thenReturn(Optional.of(project));

        // Act
        projectService.deleteProject(id);

        // Assert
        verify(projectRepository).delete(project);
    }
}