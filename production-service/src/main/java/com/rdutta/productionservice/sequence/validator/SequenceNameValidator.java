package com.rdutta.productionservice.sequence.validator;

import com.rdutta.productionservice.sequence.dto.request.CreateSequenceRequest;
import org.springframework.stereotype.Component;

@Component
public class SequenceNameValidator
        implements SequenceValidator {

    @Override
    public void validate(CreateSequenceRequest request) {

        if (request.name() == null ||
                request.name().isBlank()) {

            throw new IllegalArgumentException(
                    "Sequence name is required");
        }
    }
}