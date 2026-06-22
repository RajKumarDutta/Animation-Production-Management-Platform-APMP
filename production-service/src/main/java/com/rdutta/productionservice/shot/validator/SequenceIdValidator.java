package com.rdutta.productionservice.shot.validator;

import com.rdutta.productionservice.shot.dto.request.CreateShotRequest;
import org.springframework.stereotype.Component;

@Component
public class SequenceIdValidator implements ShotValidator {
    @Override
    public void validate(CreateShotRequest request) {
        if (request.sequenceId() == null) {
            throw new IllegalArgumentException("Sequence ID is required");
        }
    }
}
