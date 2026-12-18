package com.example.projectmanager.dto;

import com.example.projectmanager.model.TaskStatus;
import jakarta.validation.constraints.NotNull;

public record TaskStatusUpdateRequest(
    @NotNull(message = "Status is required")
    TaskStatus status
) {}