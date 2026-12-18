package com.example.projectmanager.controller;

import com.example.projectmanager.dto.ProjectRequest;
import com.example.projectmanager.model.Project;
import com.example.projectmanager.model.Task;
import com.example.projectmanager.model.TaskStatus;
import com.example.projectmanager.repository.ProjectRepository;
import com.example.projectmanager.repository.TaskRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ProjectControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private Long projectId;

    @BeforeEach
    void setUp() {
        projectRepository.deleteAll();
        taskRepository.deleteAll();
    }

    @Test
    void createProject_ReturnsCreated() throws Exception {
        ProjectRequest request = new ProjectRequest("Test Project", "Description");
        mockMvc.perform(post("/api/projects")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name", is("Test Project")));
    }

    @Test
    void getProjectSummary_ReturnsCorrectCounts() throws Exception {
        Project project = projectRepository.save(new Project("Summary Project", "Desc"));
        projectId = project.getId();

        taskRepository.save(new Task("T1", "D1", TaskStatus.TODO, project));
        taskRepository.save(new Task("T2", "D2", TaskStatus.IN_PROGRESS, project));
        taskRepository.save(new Task("T3", "D3", TaskStatus.DONE, project));

        mockMvc.perform(get("/api/projects/" + projectId + "/summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.todoCount", is(1)))
                .andExpect(jsonPath("$.inProgressCount", is(1)))
                .andExpect(jsonPath("$.doneCount", is(1)));
    }
}