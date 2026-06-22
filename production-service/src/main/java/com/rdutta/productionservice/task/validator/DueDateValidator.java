package com.rdutta.productionservice.task.validator;

import com.rdutta.productionservice.task.dto.request.CreateTaskRequest;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.Instant;

@Component
public class DueDateValidator implements TaskValidator {
    @Override
    public void validate(CreateTaskRequest request) {
        if (request.dueDate() == null) {
            throw new IllegalArgumentException("Due date is required");
        }
        if (request.dueDate().before(Timestamp.from(Instant.now()))) {
            throw new IllegalArgumentException("Due date cannot be in the past");
        }
    }
}
