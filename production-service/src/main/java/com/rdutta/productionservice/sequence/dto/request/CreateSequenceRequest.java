package com.rdutta.productionservice.sequence.dto.request;

public record CreateSequenceRequest(
        Integer movieId,
        String name
) {
}
