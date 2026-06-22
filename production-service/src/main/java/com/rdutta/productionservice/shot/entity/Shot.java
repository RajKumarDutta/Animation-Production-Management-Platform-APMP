package com.rdutta.productionservice.shot.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.rdutta.productionservice.common.enums.ShotStatus;
import com.rdutta.productionservice.sequence.entity.Sequence;
import com.rdutta.productionservice.task.entity.Task;
import jakarta.persistence.*;
import org.hibernate.annotations.DynamicUpdate;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "shots")
@DynamicUpdate
public class Shot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "shot_id")
    private Integer shotId;

    @Column(name = "shot_code", nullable = false)
    private String shotCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ShotStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "sequence_id",
            nullable = false
    )
    @JsonIgnore
    private Sequence sequence;

    @OneToMany(
            mappedBy = "shot",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Task> tasks = new ArrayList<>();

    @Version
    private Long version;

    protected Shot() {
    }

    private Shot(ShotBuilder builder) {
        this.sequence = builder.sequence;
        this.shotCode = builder.shotCode;
        this.status = builder.status;
    }

    public Integer getShotId() {
        return shotId;
    }

    public String getShotCode() {
        return shotCode;
    }

    public ShotStatus getStatus() {
        return status;
    }

    public Sequence getSequence() {
        return sequence;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public Long getVersion() {
        return version;
    }

    public void setSequence(Sequence sequence) {
        this.sequence = sequence;
    }

    public void setStatus(ShotStatus status) {
        this.status = status;
    }

    public void addTask(Task task) {
        tasks.add(task);
        task.setShot(this);
    }

    public void removeTask(Task task) {
        tasks.remove(task);
        task.setShot(null);
    }

    public static ShotBuilder builder() {
        return new ShotBuilder();
    }

    public static class ShotBuilder {
        private Sequence sequence;
        private String shotCode;
        private ShotStatus status = ShotStatus.OPEN;

        public ShotBuilder sequence(Sequence sequence) {
            this.sequence = sequence;
            return this;
        }

        public ShotBuilder shotCode(String shotCode) {
            this.shotCode = shotCode;
            return this;
        }

        public ShotBuilder status(ShotStatus status) {
            this.status = status;
            return this;
        }

        public Shot build() {
            return new Shot(this);
        }
    }
}
