package com.project.classnavigation;

import com.project.classnavigation.entity.Building;
import com.project.classnavigation.entity.ClassSession;
import com.project.classnavigation.entity.Room;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalTime;

class ClassNavigationTests {

    @Test
    void testBuildingConstructor() {
        Building b = new Building("West Univ", "Vasile Parvan 4");
        assertEquals("West Univ", b.getName());
        assertEquals("Vasile Parvan 4", b.getAddress());
    }

    @Test
    void testRoomConstructor() {
        Building b = new Building("West Univ", "Vasile Parvan 4");
        Room r = new Room("Room 101", 1, b);

        assertEquals("Room 101", r.getName());
        assertEquals(1, r.getFloor());
        assertEquals(b, r.getBuilding());
    }

    @Test
    void testClassSessionConstructor() {
        Room r = new Room();
        LocalTime start = LocalTime.of(10, 0);
        LocalTime end = LocalTime.of(12, 0);

        ClassSession session = new ClassSession("Math", "Dr. Smith", "Monday", start, end, r);

        assertEquals("Math", session.getCourseName());
        assertEquals("Dr. Smith", session.getProfessor());
    }

    @Test
    void testSessionDurationCheck() {
        LocalTime start = LocalTime.of(10, 0);
        LocalTime end = LocalTime.of(12, 0);

        assertTrue(end.isAfter(start), "End time should be after start time");
    }

    @Test
    void testBuildingRoomRelationship() {
        Building b = new Building();
        Room r1 = new Room("101", 1, b);
        Room r2 = new Room("102", 1, b);

        java.util.List<Room> myRooms = new java.util.ArrayList<>();
        myRooms.add(r1);
        myRooms.add(r2);
        b.setRooms(myRooms);

        assertEquals(2, b.getRooms().size(), "Building should have 2 rooms");
    }

    @Test
    void testClassSessionUpdate() {
        ClassSession session = new ClassSession();
        session.setCourseName("History");
        assertEquals("History", session.getCourseName());

        session.setCourseName("Advanced History");
        assertEquals("Advanced History", session.getCourseName());
    }
}