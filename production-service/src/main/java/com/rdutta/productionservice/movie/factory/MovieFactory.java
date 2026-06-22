package com.rdutta.productionservice.movie.factory;

import com.rdutta.productionservice.common.enums.MovieStatus;
import com.rdutta.productionservice.movie.dto.request.CreateMovieRequest;
import com.rdutta.productionservice.movie.entity.Movie;
import org.springframework.stereotype.Component;

@Component
public class MovieFactory {

    public Movie create(CreateMovieRequest request) {
        return Movie.builder()
                .title(request.title())
                .status(MovieStatus.PLANNING)
                .releaseDate(request.releaseDate())
                .build();
    }
}