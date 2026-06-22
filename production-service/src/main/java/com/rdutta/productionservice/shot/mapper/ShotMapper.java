package com.rdutta.productionservice.shot.mapper;

import com.rdutta.productionservice.shot.dto.response.ShotResponse;
import com.rdutta.productionservice.shot.entity.Shot;
import org.springframework.stereotype.Component;

@Component
public class ShotMapper {
    public ShotResponse toResponse(Shot shot) {
        return new ShotResponse(
                shot.getShotId(),
                shot.getSequence() != null ? shot.getSequence().getSequenceId() : null,
                shot.getShotCode(),
                shot.getStatus()
        );
    }
}
