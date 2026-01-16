package com.project.classnavigation.service;

import com.project.classnavigation.entity.ClassSession;
import com.project.classnavigation.repository.ClassSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClassSessionService {

    @Autowired
    private ClassSessionRepository repository;

    public List<ClassSession> getAllClasses() {
        List<ClassSession> sessions = repository.findAll();

        return sessions.stream()
                .sorted(Comparator.comparingInt((ClassSession s) -> getDayValue(s.getDayOfWeek()))
                        .thenComparing(ClassSession::getStartTime))
                .collect(Collectors.toList());
    }

    public ClassSession getClassById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void saveClass(ClassSession session) {
        repository.save(session);
    }

    public void deleteClass(Long id) {
        repository.deleteById(id);
    }

    private int getDayValue(String day) {
        if (day == null) return 7;
        switch (day) {
            case "Monday": return 1;
            case "Tuesday": return 2;
            case "Wednesday": return 3;
            case "Thursday": return 4;
            case "Friday": return 5;
            case "Saturday": return 6;
            case "Sunday": return 7;
            default: return 8;
        }
    }
}