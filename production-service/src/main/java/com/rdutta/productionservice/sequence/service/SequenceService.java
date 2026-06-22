package com.rdutta.productionservice.sequence.service;

import com.rdutta.productionservice.sequence.dto.request.CreateSequenceRequest;
import com.rdutta.productionservice.sequence.dto.response.SequenceResponse;

import java.util.List;

public interface SequenceService {

    SequenceResponse createSequence(
            CreateSequenceRequest request);

    SequenceResponse getSequence(Long id);

    List<SequenceResponse> getSequencesByMovie(
            Integer movieId);
}