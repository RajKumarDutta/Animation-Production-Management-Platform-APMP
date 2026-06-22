package com.rdutta.productionservice.task.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.rdutta.productionservice.common.enums.TaskStatus;
import com.rdutta.productionservice.common.enums.TaskType;
import com.rdutta.productionservice.shot.entity.Shot;
import jakarta.persistence.*;
import org.hibernate.annotations.DynamicUpdate;

import java.sql.Timestamp;

@Entity
@Table(name = "tasks")
@DynamicUpdate
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "task_id")
    private Integer taskId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "shot_id",
            nullable = false
    )
    @JsonIgnore
    private Shot shot;

    @Column(name = "artist_id", nullable = false)
    private String artistId;

    @Enumerated(EnumType.STRING)
    @Column(name = "task_type", nullable = false)
    private TaskType taskType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private TaskStatus status;

    @Column(name = "due_date", nullable = false)
    private Timestamp dueDate;

    @Version
    private Long version;

    protected Task() {
    }

    private Task(TaskBuilder builder) {
        this.shot = builder.shot;
        this.artistId = builder.artistId;
        this.taskType = builder.taskType;
        this.status = builder.status;
        this.dueDate = builder.dueDate;
    }

    public Integer getTaskId() {
        return taskId;
    }

    public Shot getShot() {
        return shot;
    }

    public String getArtistId() {
        return artistId;
    }

    public TaskType getTaskType() {
        return taskType;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public Timestamp getDueDate() {
        return dueDate;
    }

    public Long getVersion() {
        return version;
    }

    public void setShot(Shot shot) {
        this.shot = shot;
    }

    public void setArtistId(String artistId) {
        this.artistId = artistId;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public void setDueDate(Timestamp dueDate) {
        this.dueDate = dueDate;
    }

    public static TaskBuilder builder() {
        return new TaskBuilder();
    }

    public static class TaskBuilder {
        private Shot shot;
        private String artistId;
        private TaskType taskType;
        private TaskStatus status = TaskStatus.TODO;
        private Timestamp dueDate;

        public TaskBuilder shot(Shot shot) {
            this.shot = shot;
            return this;
        }

        public TaskBuilder artistId(String artistId) {
            this.artistId = artistId;
            return this;
        }

        public TaskBuilder taskType(TaskType taskType) {
            this.taskType = taskType;
            return this;
        }

        public TaskBuilder status(TaskStatus status) {
            this.status = status;
            return this;
        }

        public TaskBuilder dueDate(Timestamp dueDate) {
            this.dueDate = dueDate;
            return this;
        }

        public Task build() {
            return new Task(this);
        }
    }
}
