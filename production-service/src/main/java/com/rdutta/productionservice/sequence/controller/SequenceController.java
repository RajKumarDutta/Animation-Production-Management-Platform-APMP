package com.rdutta.productionservice.sequence.controller;

import com.rdutta.productionservice.sequence.dto.request.CreateSequenceRequest;
import com.rdutta.productionservice.sequence.dto.response.SequenceResponse;
import com.rdutta.productionservice.sequence.service.SequenceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sequences")
@Tag(name = "Sequences", description = "Manage sequences within a movie")
public class SequenceController {

    private final SequenceService sequenceService;

    public SequenceController(SequenceService sequenceService) {
        this.sequenceService = sequenceService;
    }

    @PostMapping
    @Operation(summary = "Create a sequence", description = "Creates a new sequence under a movie in OPEN status")
    public ResponseEntity<SequenceResponse> createSequence(
            @RequestBody CreateSequenceRequest request) {

        return ResponseEntity.ok(
                sequenceService.createSequence(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a sequence", description = "Retrieves a sequence by its ID")
    public ResponseEntity<SequenceResponse> getSequence(
            @Parameter(description = "Sequence ID") @PathVariable Long id) {

        return ResponseEntity.ok(
                sequenceService.getSequence(id));
    }

    @GetMapping("/movie/{movieId}")
    @Operation(summary = "Get sequences by movie", description = "Returns all sequences belonging to a given movie")
    public ResponseEntity<List<SequenceResponse>> getSequencesByMovie(
            @Parameter(description = "Movie ID") @PathVariable Integer movieId) {

        return ResponseEntity.ok(
                sequenceService.getSequencesByMovie(movieId));
    }
}