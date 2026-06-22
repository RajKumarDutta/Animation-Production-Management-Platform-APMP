package com.rdutta.productionservice.movie.controller;

import com.rdutta.productionservice.movie.dto.request.CreateMovieRequest;
import com.rdutta.productionservice.movie.dto.response.MovieResponse;
import com.rdutta.productionservice.movie.service.MovieService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/movies")
@Tag(name = "Movies", description = "Manage animation movie projects")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @PostMapping
    @Operation(summary = "Create a movie", description = "Creates a new movie project in PLANNING status")
    public ResponseEntity<MovieResponse> createMovie(
            @RequestBody @Valid CreateMovieRequest request) {

        return ResponseEntity.ok(
                movieService.createMovie(request)
        );
    }

    @GetMapping("/{id}/movie")
    @Operation(summary = "Get a movie", description = "Retrieves a movie by its ID")
    public ResponseEntity<MovieResponse> getMovie(
            @Parameter(description = "Movie ID") @PathVariable Integer id) {

        return ResponseEntity.ok(
                movieService.getMovie(id)
        );
    }
}
