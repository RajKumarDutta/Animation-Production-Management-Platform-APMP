package com.rdutta.productionservice.sequence.factory;

import com.rdutta.productionservice.common.enums.SequenceStatus;
import com.rdutta.productionservice.movie.entity.Movie;
import com.rdutta.productionservice.sequence.dto.request.CreateSequenceRequest;
import com.rdutta.productionservice.sequence.entity.Sequence;
import org.springframework.stereotype.Component;

@Component
public class SequenceFactory {

    public Sequence create(CreateSequenceRequest request, Movie movie) {

        return Sequence.builder()
                .movie(movie)
                .name(request.name())
                .status(SequenceStatus.OPEN)
                .build();
    }
}