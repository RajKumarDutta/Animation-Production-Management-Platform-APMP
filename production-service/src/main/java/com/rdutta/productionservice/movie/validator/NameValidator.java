package com.rdutta.productionservice.movie.validator;

import com.rdutta.productionservice.movie.dto.request.CreateMovieRequest;
import org.springframework.stereotype.Component;

@Component
public class NameValidator implements MovieValidator {

    @Override
    public void validate(CreateMovieRequest request) {

        if (request.title() == null ||
                request.title().isBlank()) {

            throw new IllegalArgumentException(
                    "Movie name is required");
        }
    }
}
