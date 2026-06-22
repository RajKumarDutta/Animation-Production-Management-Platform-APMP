package com.rdutta.productionservice.sequence.repository;

import com.rdutta.productionservice.sequence.entity.Sequence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SequenceRepository extends JpaRepository<Sequence, Long> {
    List<Sequence> findByMovieMovieId(Integer movieId);
}