package com.rdutta.productionservice.movie.service.impl;

import com.rdutta.productionservice.common.exception.MovieNotFoundException;
import com.rdutta.productionservice.movie.dto.request.CreateMovieRequest;
import com.rdutta.productionservice.movie.dto.response.MovieResponse;
import com.rdutta.productionservice.movie.entity.Movie;
import com.rdutta.productionservice.movie.factory.MovieFactory;
import com.rdutta.productionservice.movie.mapper.MovieMapper;
import com.rdutta.productionservice.movie.repository.MovieRepository;
import com.rdutta.productionservice.movie.service.MovieService;
import com.rdutta.productionservice.movie.validator.MovieValidator;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MovieServiceImpl implements MovieService {

    private final MovieRepository repository;
    private final MovieFactory factory;
    private final MovieMapper mapper;
    private final List<MovieValidator> validators;

    public MovieServiceImpl(MovieRepository repository, MovieFactory factory, MovieMapper mapper, List<MovieValidator> validators) {
        this.repository = repository;
        this.factory = factory;
        this.mapper = mapper;
        this.validators = validators;
    }

    @Override
    public MovieResponse createMovie(
            CreateMovieRequest request) {

        validators.forEach(v -> v.validate(request));

        Movie movie = factory.create(request);

        Movie savedMovie =
                repository.save(movie);

        return mapper.toResponse(savedMovie);
    }

    @Override
    public MovieResponse getMovie(Integer id) {

        Movie movie = repository.findById(id)
                        .orElseThrow(() -> new MovieNotFoundException("Movie not found"));

        return mapper.toResponse(movie);
    }
}