package com.rdutta.productionservice.shot.controller;

import com.rdutta.productionservice.shot.dto.request.CreateShotRequest;
import com.rdutta.productionservice.shot.dto.request.UpdateShotRequest;
import com.rdutta.productionservice.shot.dto.response.ShotResponse;
import com.rdutta.productionservice.shot.service.ShotService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/shots")
@Tag(name = "Shots", description = "Manage shots within a sequence")
public class ShotController {

    private final ShotService shotService;

    public ShotController(ShotService shotService) {
        this.shotService = shotService;
    }

    @PostMapping
    @Operation(summary = "Create a shot", description = "Creates a new shot under a sequence in OPEN status")
    public ResponseEntity<ShotResponse> createShot(
            @RequestBody CreateShotRequest request) {
        return ResponseEntity.ok(shotService.createShot(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a shot", description = "Retrieves a shot by its ID")
    public ResponseEntity<ShotResponse> getShot(
            @Parameter(description = "Shot ID") @PathVariable Integer id) {
        return ResponseEntity.ok(shotService.getShot(id));
    }

    @GetMapping("/sequence/{sequenceId}")
    @Operation(summary = "Get shots by sequence", description = "Returns all shots belonging to a given sequence")
    public ResponseEntity<List<ShotResponse>> getShotsBySequence(
            @Parameter(description = "Sequence ID") @PathVariable Long sequenceId) {
        return ResponseEntity.ok(shotService.getShotsBySequence(sequenceId));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update shot status", description = "Updates the status of an existing shot (e.g. OPEN → IN_PROGRESS → COMPLETED)")
    public ResponseEntity<ShotResponse> updateShot(
            @Parameter(description = "Shot ID") @PathVariable Integer id,
            @RequestBody UpdateShotRequest request) {
        return ResponseEntity.ok(shotService.updateShot(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a shot", description = "Deletes a shot and cascades to all its tasks")
    public ResponseEntity<Void> deleteShot(
            @Parameter(description = "Shot ID") @PathVariable Integer id) {
        shotService.deleteShot(id);
        return ResponseEntity.noContent().build();
    }
}
