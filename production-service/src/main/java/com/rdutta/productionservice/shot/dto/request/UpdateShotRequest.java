package com.rdutta.productionservice.shot.dto.request;

import com.rdutta.productionservice.common.enums.ShotStatus;

public record UpdateShotRequest(
        ShotStatus status
) {}
