package com.rdutta.productionservice.shot.service.impl;

import com.rdutta.productionservice.common.exception.SequenceNotFoundException;
import com.rdutta.productionservice.common.exception.ShotNotFoundException;
import com.rdutta.productionservice.sequence.entity.Sequence;
import com.rdutta.productionservice.sequence.repository.SequenceRepository;
import com.rdutta.productionservice.shot.dto.request.CreateShotRequest;
import com.rdutta.productionservice.shot.dto.request.UpdateShotRequest;
import com.rdutta.productionservice.shot.dto.response.ShotResponse;
import com.rdutta.productionservice.shot.entity.Shot;
import com.rdutta.productionservice.shot.factory.ShotFactory;
import com.rdutta.productionservice.shot.mapper.ShotMapper;
import com.rdutta.productionservice.shot.repository.ShotRepository;
import com.rdutta.productionservice.shot.service.ShotService;
import com.rdutta.productionservice.shot.validator.ShotValidator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ShotServiceImpl implements ShotService {

    private final ShotRepository repository;
    private final SequenceRepository sequenceRepository;
    private final ShotFactory factory;
    private final ShotMapper mapper;
    private final List<ShotValidator> validators;

    public ShotServiceImpl(ShotRepository repository, SequenceRepository sequenceRepository, ShotFactory factory, ShotMapper mapper, List<ShotValidator> validators) {
        this.repository = repository;
        this.sequenceRepository = sequenceRepository;
        this.factory = factory;
        this.mapper = mapper;
        this.validators = validators;
    }

    @Override
    public ShotResponse createShot(CreateShotRequest request) {
        validators.forEach(v -> v.validate(request));

        Sequence sequence = sequenceRepository.findById(request.sequenceId())
                .orElseThrow(() -> new SequenceNotFoundException("Sequence not found"));

        // Check if shot code is already taken in this sequence or globally (depending on uniqueness constraints)
        // Table has no unique constraint on shot_code alone, but let's check
        repository.findByShotCode(request.shotCode()).ifPresent(s -> {
            throw new IllegalArgumentException("Shot code already exists: " + request.shotCode());
        });

        Shot shot = factory.create(request, sequence);
        sequence.addShot(shot);

        Shot savedShot = repository.save(shot);
        return mapper.toResponse(savedShot);
    }

    @Override
    @Transactional(readOnly = true)
    public ShotResponse getShot(Integer id) {
        Shot shot = repository.findById(id)
                .orElseThrow(() -> new ShotNotFoundException("Shot not found"));
        return mapper.toResponse(shot);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ShotResponse> getShotsBySequence(Long sequenceId) {
        return repository.findBySequenceSequenceId(sequenceId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public ShotResponse updateShot(Integer id, UpdateShotRequest request) {
        Shot shot = repository.findById(id)
                .orElseThrow(() -> new ShotNotFoundException("Shot not found"));

        if (request.status() == null) {
            throw new IllegalArgumentException("Status is required");
        }

        shot.setStatus(request.status());
        Shot savedShot = repository.save(shot);
        return mapper.toResponse(savedShot);
    }

    @Override
    public void deleteShot(Integer id) {
        Shot shot = repository.findById(id)
                .orElseThrow(() -> new ShotNotFoundException("Shot not found"));
        
        if (shot.getSequence() != null) {
            shot.getSequence().removeShot(shot);
        }
        repository.delete(shot);
    }
}
