package com.rdutta.productionservice;

import com.rdutta.productionservice.common.enums.MovieStatus;
import com.rdutta.productionservice.common.enums.SequenceStatus;
import com.rdutta.productionservice.common.enums.ShotStatus;
import com.rdutta.productionservice.common.enums.TaskStatus;
import com.rdutta.productionservice.common.enums.TaskType;
import com.rdutta.productionservice.movie.dto.request.CreateMovieRequest;
import com.rdutta.productionservice.movie.dto.response.MovieResponse;
import com.rdutta.productionservice.movie.service.MovieService;
import com.rdutta.productionservice.sequence.dto.request.CreateSequenceRequest;
import com.rdutta.productionservice.sequence.dto.response.SequenceResponse;
import com.rdutta.productionservice.sequence.service.SequenceService;
import com.rdutta.productionservice.shot.dto.request.CreateShotRequest;
import com.rdutta.productionservice.shot.dto.request.UpdateShotRequest;
import com.rdutta.productionservice.shot.dto.response.ShotResponse;
import com.rdutta.productionservice.shot.service.ShotService;
import com.rdutta.productionservice.task.dto.request.AssignTaskRequest;
import com.rdutta.productionservice.task.dto.request.CreateTaskRequest;
import com.rdutta.productionservice.task.dto.request.UpdateTaskStatusRequest;
import com.rdutta.productionservice.task.dto.response.TaskResponse;
import com.rdutta.productionservice.task.service.TaskService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ShotAndTaskServiceTests {

    @Autowired
    private MovieService movieService;

    @Autowired
    private SequenceService sequenceService;

    @Autowired
    private ShotService shotService;

    @Autowired
    private TaskService taskService;

    @Test
    void testCreateAndLinkMovieSequenceShotAndTask() {
        // 1. Create Movie
        Timestamp movieRelease = Timestamp.from(Instant.now().plus(30, ChronoUnit.DAYS));
        CreateMovieRequest movieReq = new CreateMovieRequest("The Big Journey", "A heroic travel story", movieRelease);
        MovieResponse movieRes = movieService.createMovie(movieReq);

        assertNotNull(movieRes);
        assertNotNull(movieRes.moveId());
        assertEquals("The Big Journey", movieRes.title());
        assertEquals(MovieStatus.PLANNING, movieRes.status());

        // 2. Create Sequence
        CreateSequenceRequest seqReq = new CreateSequenceRequest(movieRes.moveId(), "Seq 01 Intro");
        SequenceResponse seqRes = sequenceService.createSequence(seqReq);

        assertNotNull(seqRes);
        assertNotNull(seqRes.sequenceId());
        assertEquals("Seq 01 Intro", seqRes.name());
        assertEquals(movieRes.moveId(), seqRes.movieId());
        assertEquals(SequenceStatus.OPEN, seqRes.status());

        // 3. Create Shot
        CreateShotRequest shotReq = new CreateShotRequest(seqRes.sequenceId(), "seq01_s010");
        ShotResponse shotRes = shotService.createShot(shotReq);

        assertNotNull(shotRes);
        assertNotNull(shotRes.shotId());
        assertEquals("seq01_s010", shotRes.shotCode());
        assertEquals(seqRes.sequenceId(), shotRes.sequenceId());
        assertEquals(ShotStatus.OPEN, shotRes.status());

        // 4. Create Task
        Timestamp taskDue = Timestamp.from(Instant.now().plus(5, ChronoUnit.DAYS));
        CreateTaskRequest taskReq = new CreateTaskRequest(
                shotRes.shotId(),
                "artist_raj",
                TaskType.ANIMATION,
                taskDue
        );
        TaskResponse taskRes = taskService.createTask(taskReq);

        assertNotNull(taskRes);
        assertNotNull(taskRes.taskId());
        assertEquals("artist_raj", taskRes.artistId());
        assertEquals(TaskType.ANIMATION, taskRes.taskType());
        assertEquals(TaskStatus.TODO, taskRes.status());
        assertEquals(shotRes.shotId(), taskRes.shotId());

        // 5. Query Tasks By Shot
        List<TaskResponse> shotTasks = taskService.getTasksByShot(shotRes.shotId());
        assertEquals(1, shotTasks.size());
        assertEquals(taskRes.taskId(), shotTasks.get(0).taskId());

        // 6. Query Tasks By Artist
        List<TaskResponse> artistTasks = taskService.getTasksByArtist("artist_raj");
        assertEquals(1, artistTasks.size());

        // 7. Update Task Status
        TaskResponse updatedTask = taskService.updateTaskStatus(taskRes.taskId(), new UpdateTaskStatusRequest(TaskStatus.IN_PROGRESS));
        assertEquals(TaskStatus.IN_PROGRESS, updatedTask.status());

        // 8. Reassign Task
        TaskResponse reassignedTask = taskService.assignTask(taskRes.taskId(), new AssignTaskRequest("artist_dutta"));
        assertEquals("artist_dutta", reassignedTask.artistId());

        // 9. Update Shot Status
        ShotResponse updatedShot = shotService.updateShot(shotRes.shotId(), new UpdateShotRequest(ShotStatus.IN_PROGRESS));
        assertEquals(ShotStatus.IN_PROGRESS, updatedShot.status());

        // 10. Delete Shot (should cascade delete Task)
        shotService.deleteShot(shotRes.shotId());
        assertThrows(RuntimeException.class, () -> shotService.getShot(shotRes.shotId()));
        assertThrows(RuntimeException.class, () -> taskService.getTask(taskRes.taskId()));
    }
}
