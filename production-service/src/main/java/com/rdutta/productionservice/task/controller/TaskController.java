package com.rdutta.productionservice.task.controller;

import com.rdutta.productionservice.task.dto.request.AssignTaskRequest;
import com.rdutta.productionservice.task.dto.request.CreateTaskRequest;
import com.rdutta.productionservice.task.dto.request.UpdateTaskStatusRequest;
import com.rdutta.productionservice.task.dto.response.TaskResponse;
import com.rdutta.productionservice.task.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
@Tag(name = "Tasks", description = "Manage production tasks assigned to shots")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    @Operation(summary = "Create a task", description = "Creates a new task under a shot in TODO status")
    public ResponseEntity<TaskResponse> createTask(
            @RequestBody CreateTaskRequest request) {
        return ResponseEntity.ok(taskService.createTask(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a task", description = "Retrieves a task by its ID")
    public ResponseEntity<TaskResponse> getTask(
            @Parameter(description = "Task ID") @PathVariable Integer id) {
        return ResponseEntity.ok(taskService.getTask(id));
    }

    @GetMapping("/shot/{shotId}")
    @Operation(summary = "Get tasks by shot", description = "Returns all tasks belonging to a given shot")
    public ResponseEntity<List<TaskResponse>> getTasksByShot(
            @Parameter(description = "Shot ID") @PathVariable Integer shotId) {
        return ResponseEntity.ok(taskService.getTasksByShot(shotId));
    }

    @GetMapping("/artist/{artistId}")
    @Operation(summary = "Get tasks by artist", description = "Returns all tasks currently assigned to a given artist")
    public ResponseEntity<List<TaskResponse>> getTasksByArtist(
            @Parameter(description = "Artist ID") @PathVariable String artistId) {
        return ResponseEntity.ok(taskService.getTasksByArtist(artistId));
    }

    @PutMapping("/{id}/assign")
    @Operation(summary = "Assign a task", description = "Reassigns a task to a different artist")
    public ResponseEntity<TaskResponse> assignTask(
            @Parameter(description = "Task ID") @PathVariable Integer id,
            @RequestBody AssignTaskRequest request) {
        return ResponseEntity.ok(taskService.assignTask(id, request));
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update task status", description = "Moves a task through its lifecycle: TODO → IN_PROGRESS → AWAITING_REVIEW → APPROVED")
    public ResponseEntity<TaskResponse> updateTaskStatus(
            @Parameter(description = "Task ID") @PathVariable Integer id,
            @RequestBody UpdateTaskStatusRequest request) {
        return ResponseEntity.ok(taskService.updateTaskStatus(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a task", description = "Permanently deletes a task")
    public ResponseEntity<Void> deleteTask(
            @Parameter(description = "Task ID") @PathVariable Integer id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
