package com.example.projectmanager.controller;

import com.example.projectmanager.dto.TaskRequest;
import com.example.projectmanager.dto.TaskResponse;
import com.example.projectmanager.dto.TaskStatusUpdateRequest;
import com.example.projectmanager.model.TaskStatus;
import com.example.projectmanager.service.TaskService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TaskControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private TaskService taskService;

    @Test
    @DisplayName("POST /api/tasks should return 201 Created")
    void createTask_Success() throws Exception {
        TaskRequest request = new TaskRequest("Test Task", "Description", TaskStatus.TODO, 1L);
        TaskResponse response = new TaskResponse(1L, "Test Task", "Description", TaskStatus.TODO, 1L);

        when(taskService.createTask(any(TaskRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.title").value("Test Task"));
    }

    @Test
    @DisplayName("GET /api/tasks/{id} should return 200 OK")
    void getTask_Success() throws Exception {
        TaskResponse response = new TaskResponse(1L, "Test Task", "Description", TaskStatus.TODO, 1L);

        when(taskService.getTask(1L)).thenReturn(response);

        mockMvc.perform(get("/api/tasks/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.title").value("Test Task"));
    }

    @Test
    @DisplayName("PATCH /api/tasks/{id}/status should return 200 OK")
    void updateTaskStatus_Success() throws Exception {
        TaskStatusUpdateRequest request = new TaskStatusUpdateRequest(TaskStatus.DONE);
        TaskResponse response = new TaskResponse(1L, "Test Task", "Description", TaskStatus.DONE, 1L);

        when(taskService.updateTaskStatus(eq(1L), any(TaskStatusUpdateRequest.class))).thenReturn(response);

        mockMvc.perform(patch("/api/tasks/1/status")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("DONE"));
    }

    @Test
    @DisplayName("POST /api/tasks should return 400 Bad Request for invalid input")
    void createTask_InvalidInput() throws Exception {
        // Missing title (violates @NotBlank)
        TaskRequest request = new TaskRequest("", "Description", TaskStatus.TODO, 1L);

        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }
}