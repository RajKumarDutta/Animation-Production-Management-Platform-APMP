package com.rdutta.productionservice.movie.validator;

import com.rdutta.productionservice.movie.dto.request.CreateMovieRequest;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.Instant;

@Component
public class ReleaseDateValidator implements MovieValidator {

    @Override
    public void validate(CreateMovieRequest request) {

        if (request.releaseDate() != null &&
                request.releaseDate().before(Timestamp.from(Instant.now()))) {

            throw new IllegalArgumentException(
                    "Release date cannot be in past");
        }
    }
}