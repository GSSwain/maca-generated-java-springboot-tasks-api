package com.example.projectmanager.repository;

import com.example.projectmanager.model.Project;
import com.example.projectmanager.model.Task;
import com.example.projectmanager.model.TaskStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
public class TaskRepositoryTest {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Test
    @Transactional
    void shouldSaveAndFindByProjectId() {
        // Arrange
        Project project = new Project("Parent Project", "Parent Description");
        projectRepository.save(project);

        Task task1 = new Task("Task 1", "Desc 1", TaskStatus.TODO, project);
        Task task2 = new Task("Task 2", "Desc 2", TaskStatus.DONE, project);
        taskRepository.save(task1);
        taskRepository.save(task2);

        // Act
        List<Task> tasks = taskRepository.findByProjectId(project.getId());

        // Assert
        assertThat(tasks).hasSize(2);
        assertThat(tasks).extracting(Task::getTitle).containsExactlyInAnyOrder("Task 1", "Task 2");
    }

    @Test
    @Transactional
    void shouldReturnEmptyListWhenNoTasksExistForProjectId() {
        // Act
        List<Task> tasks = taskRepository.findByProjectId(999L);

        // Assert
        assertThat(tasks).isEmpty();
    }
}