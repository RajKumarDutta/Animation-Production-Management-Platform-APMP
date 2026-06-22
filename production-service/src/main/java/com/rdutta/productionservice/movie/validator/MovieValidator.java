package com.rdutta.productionservice.movie.validator;

import com.rdutta.productionservice.movie.dto.request.CreateMovieRequest;

public interface MovieValidator {
    void validate(CreateMovieRequest request);
}
