package com.rdutta.productionservice.movie.entity;

import com.rdutta.productionservice.common.enums.MovieStatus;
import com.rdutta.productionservice.sequence.entity.Sequence;
import jakarta.persistence.*;
import org.hibernate.annotations.DynamicUpdate;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "movies")
@DynamicUpdate
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "movie_id")
    private Integer movieId;

    @Column(name = "title", nullable = false)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private MovieStatus status;

    @OneToMany(
            mappedBy = "movie",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Sequence> sequences = new ArrayList<>();

    @Column(name = "release_date")
    private Timestamp releaseDate;

    @Version
    private Long version;

    protected Movie() {
    }

    private Movie(MovieBuilder builder) {
        this.title = builder.title;
        this.status = builder.status;
        this.releaseDate = builder.releaseDate;
    }

    public Integer getMovieId() {
        return movieId;
    }

    public String getTitle() {
        return title;
    }

    public MovieStatus getStatus() {
        return status;
    }

    public Timestamp getReleaseDate() {
        return releaseDate;
    }

    public Long getVersion() {
        return version;
    }

    public List<Sequence> getSequences() {
        return sequences;
    }

    /**
     * Maintain both sides of relationship
     */
    public void addSequence(Sequence sequence) {
        sequences.add(sequence);
        sequence.setMovie(this);
    }

    /**
     * Maintain both sides of relationship
     */
    public void removeSequence(Sequence sequence) {
        sequences.remove(sequence);
        sequence.setMovie(null);
    }

    public static MovieBuilder builder() {
        return new MovieBuilder();
    }

    public static class MovieBuilder {

        private String title;

        private MovieStatus status;

        private Timestamp releaseDate;

        public MovieBuilder() {
            this.status = MovieStatus.PLANNING;
        }

        public MovieBuilder title(String title) {
            this.title = title;
            return this;
        }

        public MovieBuilder status(MovieStatus status) {
            this.status = status;
            return this;
        }

        public MovieBuilder releaseDate(Timestamp releaseDate) {
            this.releaseDate = releaseDate;
            return this;
        }

        public Movie build() {
            return new Movie(this);
        }
    }
}