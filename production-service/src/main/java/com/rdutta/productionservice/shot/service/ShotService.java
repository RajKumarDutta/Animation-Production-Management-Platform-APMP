package com.rdutta.productionservice.shot.service;

import com.rdutta.productionservice.shot.dto.request.CreateShotRequest;
import com.rdutta.productionservice.shot.dto.request.UpdateShotRequest;
import com.rdutta.productionservice.shot.dto.response.ShotResponse;

import java.util.List;

public interface ShotService {
    ShotResponse createShot(CreateShotRequest request);
    ShotResponse getShot(Integer id);
    List<ShotResponse> getShotsBySequence(Long sequenceId);
    ShotResponse updateShot(Integer id, UpdateShotRequest request);
    void deleteShot(Integer id);
}
