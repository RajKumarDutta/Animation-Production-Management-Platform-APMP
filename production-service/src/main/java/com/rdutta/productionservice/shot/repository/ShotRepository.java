package com.rdutta.productionservice.shot.repository;

import com.rdutta.productionservice.shot.entity.Shot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShotRepository extends JpaRepository<Shot, Integer> {
    List<Shot> findBySequenceSequenceId(Long sequenceId);
    Optional<Shot> findByShotCode(String shotCode);
}
