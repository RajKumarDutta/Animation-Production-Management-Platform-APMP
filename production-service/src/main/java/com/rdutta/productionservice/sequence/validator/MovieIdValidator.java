package com.rdutta.productionservice.sequence.validator;

import com.rdutta.productionservice.sequence.dto.request.CreateSequenceRequest;
import org.springframework.stereotype.Component;

@Component
public class MovieIdValidator
        implements SequenceValidator {

    @Override
    public void validate(CreateSequenceRequest request) {

        if (request.movieId() == null) {

            throw new IllegalArgumentException(
                    "Movie id is required");
        }
    }
}