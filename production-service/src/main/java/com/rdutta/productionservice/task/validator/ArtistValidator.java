package com.rdutta.productionservice.task.validator;

import com.rdutta.productionservice.task.dto.request.CreateTaskRequest;
import org.springframework.stereotype.Component;

@Component
public class ArtistValidator implements TaskValidator {
    @Override
    public void validate(CreateTaskRequest request) {
        if (request.artistId() == null || request.artistId().isBlank()) {
            throw new IllegalArgumentException("Artist ID is required");
        }
    }
}
