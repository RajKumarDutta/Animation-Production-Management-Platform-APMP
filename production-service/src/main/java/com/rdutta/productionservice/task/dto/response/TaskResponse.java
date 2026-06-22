package com.rdutta.productionservice.task.dto.response;

import com.rdutta.productionservice.common.enums.TaskStatus;
import com.rdutta.productionservice.common.enums.TaskType;
import java.sql.Timestamp;

public record TaskResponse(
        Integer taskId,
        Integer shotId,
        String artistId,
        TaskType taskType,
        TaskStatus status,
        Timestamp dueDate
) {}
