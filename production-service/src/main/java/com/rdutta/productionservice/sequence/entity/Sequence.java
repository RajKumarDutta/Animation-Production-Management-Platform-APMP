package com.rdutta.productionservice.sequence.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.rdutta.productionservice.common.enums.SequenceStatus;
import com.rdutta.productionservice.movie.entity.Movie;
import com.rdutta.productionservice.shot.entity.Shot;
import jakarta.persistence.*;
import org.hibernate.annotations.DynamicUpdate;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sequences")
@DynamicUpdate
public class Sequence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sequence_id")
    private Long sequenceId;

    @Column(name = "name", nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private SequenceStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "movie_id",
            nullable = false
    )
    @JsonIgnore
    private Movie movie;

    @OneToMany(
            mappedBy = "sequence",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Shot> shots = new ArrayList<>();

    @Version
    private Long version;

    protected Sequence() {
    }

    private Sequence(SequenceBuilder builder) {
        this.movie = builder.movie;
        this.name = builder.name;
        this.status = builder.status;
    }

    public Long getSequenceId() {
        return sequenceId;
    }

    public String getName() {
        return name;
    }

    public SequenceStatus getStatus() {
        return status;
    }

    public Movie getMovie() {
        return movie;
    }

    public Long getVersion() {
        return version;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public List<Shot> getShots() {
        return shots;
    }

    public void addShot(Shot shot) {
        shots.add(shot);
        shot.setSequence(this);
    }

    public void removeShot(Shot shot) {
        shots.remove(shot);
        shot.setSequence(null);
    }

    public static SequenceBuilder builder() {
        return new SequenceBuilder();
    }

    public static class SequenceBuilder {

        private Movie movie;

        private String name;

        private SequenceStatus status =
                SequenceStatus.OPEN;

        public SequenceBuilder movie(Movie movie) {
            this.movie = movie;
            return this;
        }

        public SequenceBuilder name(String name) {
            this.name = name;
            return this;
        }

        public SequenceBuilder status(
                SequenceStatus status) {
            this.status = status;
            return this;
        }

        public Sequence build() {
            return new Sequence(this);
        }
    }
}