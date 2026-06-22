package com.rdutta.productionservice.shot.validator;

import com.rdutta.productionservice.shot.dto.request.CreateShotRequest;
import org.springframework.stereotype.Component;

@Component
public class ShotCodeValidator implements ShotValidator {
    @Override
    public void validate(CreateShotRequest request) {
        if (request.shotCode() == null || request.shotCode().isBlank()) {
            throw new IllegalArgumentException("Shot code is required");
        }
    }
}
