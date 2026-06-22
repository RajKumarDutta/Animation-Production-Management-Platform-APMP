package com.rdutta.productionservice.movie.mapper;

import com.rdutta.productionservice.movie.dto.response.MovieResponse;
import com.rdutta.productionservice.movie.entity.Movie;
import org.springframework.stereotype.Component;

@Component
public class MovieMapper {

    public MovieResponse toResponse(Movie movie) {

        return new MovieResponse(
                movie.getMovieId(),
                movie.getTitle(),
                movie.getStatus()
        );
    }
}
