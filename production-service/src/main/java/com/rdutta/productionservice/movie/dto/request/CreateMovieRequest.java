package com.rdutta.productionservice.movie.dto.request;

import java.sql.Timestamp;

public record CreateMovieRequest(
        String title,
        String description,
        Timestamp releaseDate
) {}