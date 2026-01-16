package com.project.classnavigation.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "room")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "room_id")
    private Long id;

    @Column(nullable = false)
    private String name;

    private int floor;

    // Many Rooms belong to One Building
    @ManyToOne
    @JoinColumn(name = "building_id", nullable = false)
    private Building building;

    // --- Constructors ---
    public Room() {}

    public Room(String name, int floor, Building building) {
        this.name = name;
        this.floor = floor;
        this.building = building;
    }

    // --- Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getFloor() { return floor; }
    public void setFloor(int floor) { this.floor = floor; }

    public Building getBuilding() { return building; }
    public void setBuilding(Building building) { this.building = building; }
}