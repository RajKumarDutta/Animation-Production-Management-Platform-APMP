package com.rdutta.productionservice.sequence.dto.response;

import com.rdutta.productionservice.common.enums.SequenceStatus;

public record SequenceResponse(
        Long sequenceId,
        Integer movieId,
        String name,
        SequenceStatus status
) {
}