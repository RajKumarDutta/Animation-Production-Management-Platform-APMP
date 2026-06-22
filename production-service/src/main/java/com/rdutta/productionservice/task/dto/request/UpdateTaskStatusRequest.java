package com.rdutta.productionservice.task.dto.request;

import com.rdutta.productionservice.common.enums.TaskStatus;

public record UpdateTaskStatusRequest(
        TaskStatus status
) {}
