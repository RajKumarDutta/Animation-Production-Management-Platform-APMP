package com.rdutta.productionservice.movie.dto.response;

import com.rdutta.productionservice.common.enums.MovieStatus;

public record MovieResponse(
        int moveId,
        String title,
        MovieStatus status
) {}