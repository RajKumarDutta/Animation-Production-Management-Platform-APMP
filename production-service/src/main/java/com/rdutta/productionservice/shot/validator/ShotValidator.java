package com.rdutta.productionservice.shot.validator;

import com.rdutta.productionservice.shot.dto.request.CreateShotRequest;

public interface ShotValidator {
    void validate(CreateShotRequest request);
}
