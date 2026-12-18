package com.example.projectmanager.dto;

import com.example.projectmanager.model.TaskStatus;

public record TaskResponse(
    Long id,
    String title,
    String description,
    TaskStatus status,
    Long projectId
) {}