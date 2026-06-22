package com.rdutta.productionservice.task.mapper;

import com.rdutta.productionservice.task.dto.response.TaskResponse;
import com.rdutta.productionservice.task.entity.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {
    public TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getTaskId(),
                task.getShot() != null ? task.getShot().getShotId() : null,
                task.getArtistId(),
                task.getTaskType(),
                task.getStatus(),
                task.getDueDate()
        );
    }
}
