package com.rdutta.productionservice.sequence.service.impl;

import com.rdutta.productionservice.common.exception.MovieNotFoundException;
import com.rdutta.productionservice.movie.entity.Movie;
import com.rdutta.productionservice.movie.repository.MovieRepository;
import com.rdutta.productionservice.sequence.dto.request.CreateSequenceRequest;
import com.rdutta.productionservice.sequence.dto.response.SequenceResponse;
import com.rdutta.productionservice.sequence.entity.Sequence;
import com.rdutta.productionservice.sequence.factory.SequenceFactory;
import com.rdutta.productionservice.sequence.mapper.SequenceMapper;
import com.rdutta.productionservice.sequence.repository.SequenceRepository;
import com.rdutta.productionservice.sequence.service.SequenceService;
import com.rdutta.productionservice.sequence.validator.SequenceValidator;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SequenceServiceImpl
        implements SequenceService {

    private final SequenceRepository repository;
    private final MovieRepository movieRepository;
    private final SequenceFactory factory;
    private final SequenceMapper mapper;
    private final List<SequenceValidator> validators;

    public SequenceServiceImpl(SequenceRepository repository, MovieRepository movieRepository, SequenceFactory factory, SequenceMapper mapper, List<SequenceValidator> validators) {
        this.repository = repository;
        this.movieRepository = movieRepository;
        this.factory = factory;
        this.mapper = mapper;
        this.validators = validators;
    }

    @Override
    public SequenceResponse createSequence(
            CreateSequenceRequest request) {

        validators.forEach(v -> v.validate(request));

        Movie movie = movieRepository.findById(request.movieId())
                .orElseThrow(() -> new MovieNotFoundException("Movie not found"));

        Sequence sequence =
                factory.create(request, movie);

        Sequence savedSequence =
                repository.save(sequence);

        return mapper.toResponse(savedSequence);
    }

    @Override
    public SequenceResponse getSequence(Long id) {

        Sequence sequence =
                repository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Sequence not found"));

        return mapper.toResponse(sequence);
    }

    @Override
    public List<SequenceResponse> getSequencesByMovie(
            Integer movieId) {

        return repository.findByMovieMovieId(movieId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}