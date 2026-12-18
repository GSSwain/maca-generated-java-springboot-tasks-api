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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;

    public ProjectService(ProjectRepository projectRepository, TaskRepository taskRepository) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
    }

    @Transactional
    public ProjectResponse createProject(ProjectRequest request) {
        Project project = new Project(request.name(), request.description());
        Project savedProject = projectRepository.save(project);
        return new ProjectResponse(savedProject.getId(), savedProject.getName(), savedProject.getDescription());
    }

    @Transactional
    public ProjectResponse updateProject(Long id, ProjectRequest request) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + id));
        
        project.setName(request.name());
        project.setDescription(request.description());
        
        Project updated = projectRepository.save(project);
        return new ProjectResponse(updated.getId(), updated.getName(), updated.getDescription());
    }

    public ProjectResponse getProject(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + id));
        return new ProjectResponse(project.getId(), project.getName(), project.getDescription());
    }

    @Transactional
    public ProjectResponse deleteProject(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + id));
        projectRepository.delete(project);
        return new ProjectResponse(null, project.getName(), project.getDescription());
    }

    public ProjectSummaryResponse getProjectSummary(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + id));
        
        var tasks = taskRepository.findByProjectId(id);
        
        long todoCount = tasks.stream().filter(t -> t.getStatus() == TaskStatus.TODO).count();
        long inProgressCount = tasks.stream().filter(t -> t.getStatus() == TaskStatus.IN_PROGRESS).count();
        long doneCount = tasks.stream().filter(t -> t.getStatus() == TaskStatus.DONE).count();

        return new ProjectSummaryResponse(id, todoCount, inProgressCount, doneCount);
    }
}