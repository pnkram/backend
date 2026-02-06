package com.pattern.recognition.repository;

import com.pattern.recognition.model.Point;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatternRecognitionRepository extends JpaRepository<Point, Long> {
    boolean existsByXAndY(int x, int y);
}