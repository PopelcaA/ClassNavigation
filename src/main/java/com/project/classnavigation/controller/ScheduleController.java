package com.project.classnavigation.controller;

import com.project.classnavigation.entity.Building;
import com.project.classnavigation.entity.ClassSession;
import com.project.classnavigation.entity.Room;
import com.project.classnavigation.repository.BuildingRepository;
import com.project.classnavigation.repository.RoomRepository;
import com.project.classnavigation.service.ClassSessionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ScheduleController {

    @Autowired
    private ClassSessionService classService;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private BuildingRepository buildingRepository;

    @GetMapping("/schedule")
    public String viewSchedule(Model model) {
        List<ClassSession> classes = classService.getAllClasses();
        model.addAttribute("classes", classes);
        return "schedule";
    }

    @GetMapping("/admin")
    public String viewAdminPage(HttpSession session, Model model) {
        if (session.getAttribute("currentUser") == null) {
            return "redirect:/login";
        }

        List<ClassSession> classes = classService.getAllClasses();
        List<Building> buildings = buildingRepository.findAll();

        model.addAttribute("classes", classes);
        model.addAttribute("buildings", buildings);
        model.addAttribute("newSession", new ClassSession());

        return "admin";
    }

    @PostMapping("/admin/save")
    public String saveClass(@ModelAttribute("newSession") ClassSession session, Model model) {
        if (session.getStartTime().isAfter(session.getEndTime())) {
            model.addAttribute("errorMessage", "Error: Start time cannot be after End time.");
            return refreshAdminPage(model);
        }

        if (session.getCourseName() == null || session.getCourseName().trim().isEmpty()) {
            model.addAttribute("errorMessage", "Error: Course Name is required.");
            return refreshAdminPage(model);
        }

        classService.saveClass(session);
        return "redirect:/admin";
    }

    @PostMapping("/admin/addRoom")
    public String addRoom(@RequestParam String name, @RequestParam int floor, @RequestParam Long buildingId) {
        Building b = buildingRepository.findById(buildingId).orElse(null);
        if(b != null) {
            Room r = new Room(name, floor, b);
            roomRepository.save(r);
        }
        return "redirect:/admin";
    }
    @GetMapping("/admin/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        ClassSession session = classService.getClassById(id);

        if (session == null) {
            return "redirect:/admin";
        }

        List<Building> buildings = buildingRepository.findAll();

        model.addAttribute("classSession", session);
        model.addAttribute("buildings", buildings);

        return "edit_class";
    }

    @PostMapping("/admin/update")
    public String updateClass(@ModelAttribute("classSession") ClassSession session, Model model) {
        if (session.getStartTime().isAfter(session.getEndTime())) {
            model.addAttribute("errorMessage", "Error: Start time cannot be after End time.");
            model.addAttribute("buildings", buildingRepository.findAll());
            return "edit_class";
        }

        if (session.getCourseName() == null || session.getCourseName().trim().isEmpty()) {
            model.addAttribute("errorMessage", "Error: Course Name is required.");
            model.addAttribute("buildings", buildingRepository.findAll());
            return "edit_class";
        }

        classService.saveClass(session);
        return "redirect:/admin";
    }
    @GetMapping("/admin/delete/{id}")
    public String deleteClass(@PathVariable Long id) {
        classService.deleteClass(id);
        return "redirect:/admin";
    }

    private String refreshAdminPage(Model model) {
        model.addAttribute("classes", classService.getAllClasses());
        model.addAttribute("buildings", buildingRepository.findAll());
        return "admin";
    }
}