package com.rdutta.productionservice.task.service.impl;

import com.rdutta.productionservice.common.exception.ShotNotFoundException;
import com.rdutta.productionservice.common.exception.TaskNotFoundException;
import com.rdutta.productionservice.shot.entity.Shot;
import com.rdutta.productionservice.shot.repository.ShotRepository;
import com.rdutta.productionservice.task.dto.request.AssignTaskRequest;
import com.rdutta.productionservice.task.dto.request.CreateTaskRequest;
import com.rdutta.productionservice.task.dto.request.UpdateTaskStatusRequest;
import com.rdutta.productionservice.task.dto.response.TaskResponse;
import com.rdutta.productionservice.task.entity.Task;
import com.rdutta.productionservice.task.factory.TaskFactory;
import com.rdutta.productionservice.task.mapper.TaskMapper;
import com.rdutta.productionservice.task.repository.TaskRepository;
import com.rdutta.productionservice.task.service.TaskService;
import com.rdutta.productionservice.task.validator.TaskValidator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;
    private final ShotRepository shotRepository;
    private final TaskFactory factory;
    private final TaskMapper mapper;
    private final List<TaskValidator> validators;

    public TaskServiceImpl(TaskRepository repository, ShotRepository shotRepository, TaskFactory factory, TaskMapper mapper, List<TaskValidator> validators) {
        this.repository = repository;
        this.shotRepository = shotRepository;
        this.factory = factory;
        this.mapper = mapper;
        this.validators = validators;
    }

    @Override
    public TaskResponse createTask(CreateTaskRequest request) {
        validators.forEach(v -> v.validate(request));

        Shot shot = shotRepository.findById(request.shotId())
                .orElseThrow(() -> new ShotNotFoundException("Shot not found"));

        Task task = factory.create(request, shot);
        shot.addTask(task);

        Task savedTask = repository.save(task);
        return mapper.toResponse(savedTask);
    }

    @Override
    @Transactional(readOnly = true)
    public TaskResponse getTask(Integer id) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found"));
        return mapper.toResponse(task);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByShot(Integer shotId) {
        return repository.findByShotShotId(shotId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByArtist(String artistId) {
        return repository.findByArtistId(artistId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public TaskResponse assignTask(Integer id, AssignTaskRequest request) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found"));

        if (request.artistId() == null || request.artistId().isBlank()) {
            throw new IllegalArgumentException("Artist ID is required");
        }

        task.setArtistId(request.artistId());
        Task savedTask = repository.save(task);
        return mapper.toResponse(savedTask);
    }

    @Override
    public TaskResponse updateTaskStatus(Integer id, UpdateTaskStatusRequest request) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found"));

        if (request.status() == null) {
            throw new IllegalArgumentException("Status is required");
        }

        task.setStatus(request.status());
        Task savedTask = repository.save(task);
        return mapper.toResponse(savedTask);
    }

    @Override
    public void deleteTask(Integer id) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found"));

        if (task.getShot() != null) {
            task.getShot().removeTask(task);
        }
        repository.delete(task);
    }
}
