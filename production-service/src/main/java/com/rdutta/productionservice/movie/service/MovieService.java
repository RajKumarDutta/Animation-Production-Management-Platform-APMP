package com.rdutta.productionservice.movie.service;

import com.rdutta.productionservice.movie.dto.request.CreateMovieRequest;
import com.rdutta.productionservice.movie.dto.response.MovieResponse;

public interface MovieService {
    MovieResponse createMovie(CreateMovieRequest request);

    MovieResponse getMovie(Integer id);
}
