package com.project.classnavigation.entity;

import jakarta.persistence.*;
import java.time.LocalTime;

@Entity
@Table(name = "class_session")
public class ClassSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "session_id")
    private Long id;

    @Column(name = "course_name", nullable = false)
    private String courseName;

    private String professor;

    @Column(name = "day_of_week", nullable = false)
    private String dayOfWeek; // e.g., "Monday"

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;


    @ManyToOne
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;


    public ClassSession() {}

    public ClassSession(String courseName, String professor, String dayOfWeek, LocalTime startTime, LocalTime endTime, Room room) {
        this.courseName = courseName;
        this.professor = professor;
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
        this.room = room;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getProfessor() { return professor; }
    public void setProfessor(String professor) { this.professor = professor; }

    public String getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }

    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }

    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }

    public Room getRoom() { return room; }
    public void setRoom(Room room) { this.room = room; }
}