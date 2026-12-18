package com.example.projectmanager.dto;

public record ProjectSummaryResponse(
    Long projectId,
    long todoCount,
    long inProgressCount,
    long doneCount
) {}