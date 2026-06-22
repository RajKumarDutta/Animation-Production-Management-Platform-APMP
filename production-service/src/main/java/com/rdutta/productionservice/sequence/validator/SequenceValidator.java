package com.rdutta.productionservice.sequence.validator;

import com.rdutta.productionservice.sequence.dto.request.CreateSequenceRequest;

public interface SequenceValidator {

    void validate(CreateSequenceRequest request);
}