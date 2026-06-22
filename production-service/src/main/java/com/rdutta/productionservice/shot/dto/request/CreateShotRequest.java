package com.rdutta.productionservice.shot.dto.request;

public record CreateShotRequest(
        Long sequenceId,
        String shotCode
) {}
