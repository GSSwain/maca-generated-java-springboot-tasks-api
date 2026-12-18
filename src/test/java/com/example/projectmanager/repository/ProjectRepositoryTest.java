package com.example.projectmanager.repository;

import com.example.projectmanager.model.Project;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
public class ProjectRepositoryTest {

    @Autowired
    private ProjectRepository projectRepository;

    @Test
    @Transactional
    void shouldSaveAndFindProject() {
        // Arrange
        Project project = new Project("Test Project", "Description of the test project");

        // Act
        Project savedProject = projectRepository.save(project);
        Optional<Project> foundProject = projectRepository.findById(savedProject.getId());

        // Assert
        assertThat(foundProject).isPresent();
        assertThat(foundProject.get().getName()).isEqualTo("Test Project");
        assertThat(foundProject.get().getDescription()).isEqualTo("Description of the test project");
    }

    @Test
    @Transactional
    void shouldReturnEmptyOptionalWhenProjectDoesNotExist() {
        // Act
        Optional<Project> foundProject = projectRepository.findById(999L);

        // Assert
        assertThat(foundProject).isEmpty();
    }
}