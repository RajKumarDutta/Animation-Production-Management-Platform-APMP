package com.rdutta.productionservice.shot.dto.response;

import com.rdutta.productionservice.common.enums.ShotStatus;

public record ShotResponse(
        Integer shotId,
        Long sequenceId,
        String shotCode,
        ShotStatus status
) {}
