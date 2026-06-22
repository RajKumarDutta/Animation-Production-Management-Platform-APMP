package com.rdutta.productionservice.task.validator;

import com.rdutta.productionservice.task.dto.request.CreateTaskRequest;

public interface TaskValidator {
    void validate(CreateTaskRequest request);
}
