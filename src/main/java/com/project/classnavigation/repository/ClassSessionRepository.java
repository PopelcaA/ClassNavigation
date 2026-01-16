package com.project.classnavigation.repository;

import com.project.classnavigation.entity.ClassSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ClassSessionRepository extends JpaRepository<ClassSession, Long> {
    List<ClassSession> findByDayOfWeek(String dayOfWeek);

    List<ClassSession> findByCourseNameContainingIgnoreCase(String courseName);
}