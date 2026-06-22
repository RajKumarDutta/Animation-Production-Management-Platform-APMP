package com.rdutta.productionservice.shot.factory;

import com.rdutta.productionservice.common.enums.ShotStatus;
import com.rdutta.productionservice.sequence.entity.Sequence;
import com.rdutta.productionservice.shot.dto.request.CreateShotRequest;
import com.rdutta.productionservice.shot.entity.Shot;
import org.springframework.stereotype.Component;

@Component
public class ShotFactory {
    public Shot create(CreateShotRequest request, Sequence sequence) {
        return Shot.builder()
                .sequence(sequence)
                .shotCode(request.shotCode())
                .status(ShotStatus.OPEN)
                .build();
    }
}
