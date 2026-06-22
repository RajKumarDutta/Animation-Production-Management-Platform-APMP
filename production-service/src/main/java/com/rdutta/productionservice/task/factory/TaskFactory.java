package com.rdutta.productionservice.task.factory;

import com.rdutta.productionservice.common.enums.TaskStatus;
import com.rdutta.productionservice.shot.entity.Shot;
import com.rdutta.productionservice.task.dto.request.CreateTaskRequest;
import com.rdutta.productionservice.task.entity.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskFactory {
    public Task create(CreateTaskRequest request, Shot shot) {
        return Task.builder()
                .shot(shot)
                .artistId(request.artistId())
                .taskType(request.taskType())
                .dueDate(request.dueDate())
                .status(TaskStatus.TODO)
                .build();
    }
}
