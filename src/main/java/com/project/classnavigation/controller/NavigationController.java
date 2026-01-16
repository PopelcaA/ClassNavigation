package com.project.classnavigation.controller;

import com.project.classnavigation.entity.Building;
import com.project.classnavigation.repository.BuildingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
public class NavigationController {

    @Autowired
    private BuildingRepository buildingRepository;

    @GetMapping("/navigation")
    public String showNavigationPage(@RequestParam(required = false) Long startId,
                                     @RequestParam(required = false) Long endId,
                                     Model model) {

        List<Building> buildings = buildingRepository.findAll();
        model.addAttribute("buildings", buildings);

        if (startId != null && endId != null) {
            Building start = buildingRepository.findById(startId).orElse(null);
            Building end = buildingRepository.findById(endId).orElse(null);

            if (start != null && end != null) {
                model.addAttribute("startBuilding", start);
                model.addAttribute("endBuilding", end);

                String mapUrl = "https://www.google.com/maps/dir/?api=1"
                        + "&origin=" + start.getLatitude() + "," + start.getLongitude()
                        + "&destination=" + end.getLatitude() + "," + end.getLongitude()
                        + "&travelmode=walking";

                model.addAttribute("mapUrl", mapUrl);
            }
        }
        return "navigation";
    }
}