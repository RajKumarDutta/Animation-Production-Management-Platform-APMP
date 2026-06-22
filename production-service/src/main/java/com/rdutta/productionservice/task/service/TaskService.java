package com.rdutta.productionservice.task.service;

import com.rdutta.productionservice.task.dto.request.AssignTaskRequest;
import com.rdutta.productionservice.task.dto.request.CreateTaskRequest;
import com.rdutta.productionservice.task.dto.request.UpdateTaskStatusRequest;
import com.rdutta.productionservice.task.dto.response.TaskResponse;

import java.util.List;

public interface TaskService {
    TaskResponse createTask(CreateTaskRequest request);
    TaskResponse getTask(Integer id);
    List<TaskResponse> getTasksByShot(Integer shotId);
    List<TaskResponse> getTasksByArtist(String artistId);
    TaskResponse assignTask(Integer id, AssignTaskRequest request);
    TaskResponse updateTaskStatus(Integer id, UpdateTaskStatusRequest request);
    void deleteTask(Integer id);
}
