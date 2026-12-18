# Technical Specification: Project & Task Management REST API

## Overview
This project is a greenfield Java 21 Spring Boot 3 REST API designed to manage projects and their associated tasks. It utilizes Spring Data JPA for persistence, an H2 in-memory database for rapid development/testing, and Jakarta Bean Validation for input integrity. The system provides standard CRUD operations and a specific summary endpoint to aggregate task statuses per project.

## Public Interfaces & Integration Contracts

### Exceptions
- `com.example.projectmanager.exception.ResourceNotFoundException`: Thrown when a requested Project or Task ID does not exist.
  - `public ResourceNotFoundException(String message)`

### DTOs (Data Transfer Objects)
- `com.example.projectmanager.dto.ProjectRequest`: `String name`, `String description`
- `com.example.projectmanager.dto.ProjectResponse`: `Long id`, `String name`, `String description`
- `com.example.projectmanager.dto.TaskRequest`: `String title`, `String description`, `TaskStatus status`, `Long projectId`
- `com.example.projectmanager.dto.TaskResponse`: `Long id`, `String title`, `String description`, `TaskStatus status`, `Long projectId`
- `com.example.projectmanager.dto.ProjectSummaryResponse`: `Long projectId`, `long todoCount`, `long inProgressCount`, `long doneCount`
- `com.example.projectmanager.dto.TaskStatusUpdateRequest`: `TaskStatus status`

### Services
- `com.example.projectmanager.service.ProjectService`:
  - `ProjectResponse createProject(ProjectRequest request)`
  - `ProjectResponse updateProject(Long id, ProjectRequest request)`
  - `ProjectResponse getProject(Long id)`
  - `ProjectResponse deleteProject(Long id)`
  - `ProjectSummaryResponse getProjectSummary(Long id)`
- `com.example.projectmanager.service.TaskService`:
  - `TaskResponse createTask(TaskRequest request)`
  - `TaskResponse updateTask(Long id, TaskRequest request)`
  - `TaskResponse getTask(Long id)`
  - `void deleteTask(Long id)`
  - `TaskResponse updateTaskStatus(Long id, TaskStatus status)`

## Implementation Tasks
- **T1**: Initialize Gradle Project [COMPLEXITY: SIMPLE] [DEPENDS: none] [FILES: build.gradle.kts, settings.gradle.kts, gradlew, gradlew.bat, gradle/wrapper/gradle-wrapper.properties]
  Generate the Gradle wrapper and configuration files for Java 21, Spring Boot 3, and Gradle 9.9.4, including the junit-platform-launcher dependency.
- **T2**: Configure Application Properties [COMPLEXITY: SIMPLE] [DEPENDS: T1] [FILES: src/main/resources/application.yml]
  Configure H2 in-memory database settings and JPA properties (hibernate.ddl-auto=update).
- **T3**: Define Domain Entities and Enums [COMPLEXITY: SIMPLE] [DEPENDS: T2] [FILES: src/main/java/com/example/projectmanager/model/Project.java, src/main/java/com/example/projectmanager/model/Task.java, src/main/java/com/example/projectmanager/model/TaskStatus.java]
  Create Project and Task entities with @Entity and @ManyToOne relationships. Define TaskStatus enum (TODO, IN_PROGRESS, DONE).
- **T4**: Create Repositories [COMPLEXITY: SIMPLE] [DEPENDS: T3] [FILES: src/main/java/com/example/projectmanager/repository/ProjectRepository.java, src/main/java/com/example/projectmanager/repository/TaskRepository.java]
  Define Spring Data JPA interfaces for Project and Task extending JpaRepository.
- **T5**: Unit Test Repositories [COMPLEXITY: SIMPLE] [DEPENDS: T4] [FILES: src/test/java/com/example/projectmanager/repository/ProjectRepositoryTest.java]
  Verify basic persistence operations using @DataJpaTest.
- **T6**: Define DTOs [COMPLEXITY: SIMPLE] [DEPENDS: T3] [FILES: src/main/java/com/example/projectmanager/dto/*.java]
  Create all request/response DTOs with Jakarta Bean Validation annotations (e.g., @NotNull, @Size).
- **T7**: Implement Global Exception Handler [COMPLEXITY: SIMPLE] [DEPENDS: T6] [FILES: src/main/java/com/example/projectmanager/exception/GlobalExceptionHandler.java, src/main/java/com/example/projectmanager/exception/ResourceNotFoundException.java]
  Create a @RestControllerAdvice to catch MethodArgumentNotValidException and ResourceNotFoundException, returning structured JSON error responses.
- **T8**: Implement Project Service [COMPLEXITY: SIMPLE] [DEPENDS: T6, T4] [FILES: src/main/java/com/example/projectmanager/service/ProjectService.java]
  Implement CRUD logic and the getProjectSummary logic which aggregates Task counts by status for a given projectId.
- **T9**: Implement Task Service [COMPLEXITY: SIMPLE] [DEPENDS: T6, T4] [FILES: src/main/java/com/example/projectmanager/service/TaskService.java]
  Implement CRUD logic and the updateTaskStatus logic.
- **T10**: Unit Test Services [COMPLEXITY: SIMPLE] [DEPENDS: T8, T9] [FILES: src/test/java/com/example/projectmanager/service/ProjectServiceTest.java, src/test/java/com/example/projectmanager/service/TaskServiceTest.java]
  Write JUnit 5 tests using Mockito to verify service logic and summary calculations.
- **T11**: Implement Project Controller [COMPLEXITY: SIMPLE] [DEPENDS: T8] [FILES: src/main/java/com/example/projectmanager/controller/ProjectController.java]
  Expose REST endpoints for /api/projects and /api/projects/{id}/summary.
- **T12**: Implement Task Controller [COMPLEXITY: SIMPLE] [DEPENDS: T9] [FILES: src/main/java/com/example/projectmanager/controller/TaskController.java]
  Expose REST endpoints for /api/tasks and PATCH /api/tasks/{id}/status.
- **T13**: Project Integration Tests [COMPLEXITY: SIMPLE] [DEPENDS: T11] [FILES: src/test/java/com/example/projectmanager/controller/ProjectControllerIntegrationTest.java]
  Write MockMvc tests to verify Project CRUD and summary endpoints.
- **T14**: Task Integration Tests [COMPLEXITY: SIMPLE] [DEPENDS: T12] [FILES: src/test/java/com/example/projectmanager/controller/TaskControllerIntegrationTest.java]
  Write MockMvc tests to verify Task CRUD and status update endpoints.

## Automated Testing Specification
- **Unit Tests**: Every service method must have a corresponding test case in `src/test/java/.../service/`. Mock all repository dependencies.
- **Integration Tests**: Use `@WebMvcTest` or `@SpringBootTest` with `MockMvc` to verify:
  - `POST /api/projects` returns 201 Created.
  - `GET /api/projects/{id}/summary` returns correct counts.
  - `PATCH /api/tasks/{id}/status` updates the status correctly.
  - Invalid inputs (e.g., missing fields) return 400 Bad Request via `GlobalExceptionHandler`.
- **Database**: Use H2 in-memory database for all integration tests to ensure isolation.