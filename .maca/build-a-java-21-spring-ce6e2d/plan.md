# Implementation Plan: Project & Task Management REST API

This plan outlines the steps to build a Java 21 Spring Boot 3 REST API for managing projects and tasks using Gradle, Spring Data JPA, and an H2 in-memory database.

## Project Structure Overview
The project will follow the standard Maven/Gradle directory layout:
- `src/main/java/com/example/projectmanager/` (Source code)
- `src/main/resources/` (Configuration files)
- `src/test/java/com/example/projectmanager/` (Test code)

## Implementation Steps

### Phase 1: Project Initialization & Build Configuration
1.  **Initialize Gradle Project**: Create the root directory and the Gradle wrapper files.
2.  **Configure Build Script**: Define the Kotlin DSL build configuration, including Java 21, Spring Boot 3, and necessary dependencies (JPA, H2, Validation, Web).
3.  **Configure Test Environment**: Ensure JUnit 5 is configured with the required `junit-platform-launcher`.

### Phase 2: Domain Model & Persistence Layer
4.  **Define Entities**: Create the `Project` and `Task` entities with Jakarta Persistence annotations.
5.  **Define Enums**: Create a `TaskStatus` enum (TODO, IN_PROGRESS, DONE).
6.  **Create Repositories**: Define Spring Data JPA repositories for both `Project` and `Task`.
7.  **Database Configuration**: Configure `application.yml` for H2 in-memory database and JPA properties.

### Phase 3: DTOs & Exception Handling
8.  **Create DTOs**: Define Request/Response objects for Project CRUD, Task CRUD, and the Project Summary.
9.  **Global Exception Handler**: Implement a `@RestControllerAdvice` to handle `MethodArgumentNotValidException`, `EntityNotFoundException`, and other common errors.

### Phase 4: Service Layer
10. **Project Service**: Implement logic for project CRUD and the summary calculation (counting tasks by status).
11. **Task Service**: Implement logic for task CRUD and status updates.

### Phase 5: Controller Layer
12. **Project Controller**: Implement endpoints for `/api/projects` and `/api/projects/{id}/summary`.
13. **Task Controller**: Implement endpoints for `/api/tasks` and the PATCH endpoint for status updates.

### Phase 6: Testing
14. **Unit Tests**: Write JUnit 5 tests for the Service layer logic.
15. **Integration Tests**: Write MockMvc tests for all REST endpoints to verify status codes and JSON responses.

---

## File Manifest

### Build & Configuration
- [NEW] `build.gradle.kts` (Main build configuration)
- [NEW] `settings.gradle.kts` (Project settings)
- [NEW] `gradlew` (Unix wrapper script)
- [NEW] `gradlew.bat` (Windows wrapper script)
- [NEW] `gradle/wrapper/gradle-wrapper.properties` (Gradle version pinning)
- [NEW] `src/main/resources/application.yml` (H2 and Spring configurations)

### Domain Model & Persistence
- [NEW] `src/main/java/com/example/projectmanager/model/Project.java`
- [NEW] `src/main/java/com/example/projectmanager/model/Task.java`
- [NEW] `src/main/java/com/example/projectmanager/model/TaskStatus.java`
- [NEW] `src/main/java/com/example/projectmanager/repository/ProjectRepository.java`
- [NEW] `src/main/java/com/example/projectmanager/repository/TaskRepository.java`

### Data Transfer Objects (DTOs)
- [NEW] `src/main/java/com/example/projectmanager/dto/ProjectRequest.java`
- [NEW] `src/main/java/com/example/projectmanager/dto/ProjectResponse.java`
- [NEW] `src/main/java/com/example/projectmanager/dto/TaskRequest.java`
- [NEW] `src/main/java/com/example/projectmanager/dto/TaskResponse.java`
- [NEW] `src/main/java/com/example/projectmanager/dto/ProjectSummaryResponse.java`
- [NEW] `src/main/java/com/example/projectmanager/dto/TaskStatusUpdateRequest.java`

### Service Layer
- [NEW] `src/main/java/com/example/projectmanager/service/ProjectService.java`
- [NEW] `src/main/java/com/example/projectmanager/service/TaskService.java`

### Controller Layer
- [NEW] `src/main/java/com/example/projectmanager/controller/ProjectController.java`
- [NEW] `src/main/java/com/example/projectmanager/controller/TaskController.java`

### Exception Handling
- [NEW] `src/main/java/com/example/projectmanager/exception/GlobalExceptionHandler.java`
- [NEW] `src/main/java/com/example/projectmanager/exception/ResourceNotFoundException.java`

### Testing
- [NEW] `src/test/java/com/example/projectmanager/service/ProjectServiceTest.java`
- [NEW] `src/test/java/com/example/projectmanager/service/TaskServiceTest.java`
- [NEW] `src/test/java/com/example/projectmanager/controller/ProjectControllerIntegrationTest.java`
- [NEW] `src/test/java/com/example/projectmanager/controller/TaskControllerIntegrationTest.java`

### Entrypoint
- [NEW] `src/main/java/com/example/projectmanager/ProjectManagerApplication.java` (Main Spring Boot Application)