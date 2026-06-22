package com.rdutta.productionservice.task.dto.request;

import com.rdutta.productionservice.common.enums.TaskType;
import java.sql.Timestamp;

public record CreateTaskRequest(
        Integer shotId,
        String artistId,
        TaskType taskType,
        Timestamp dueDate
) {}
