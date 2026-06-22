package com.rdutta.productionservice.sequence.mapper;

import com.rdutta.productionservice.sequence.dto.response.SequenceResponse;
import com.rdutta.productionservice.sequence.entity.Sequence;
import org.springframework.stereotype.Component;

@Component
public class SequenceMapper {

    public SequenceResponse toResponse(Sequence sequence) {

        return new SequenceResponse(
                sequence.getSequenceId(),
                sequence.getMovie() != null ? sequence.getMovie().getMovieId() : null,
                sequence.getName(),
                sequence.getStatus()
        );
    }
}