package com.medical.system.controllers;

import com.medical.system.services.MedicalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.HashMap;
import java.util.Map;

@Controller
public class HomeController {

    @Autowired
    private MedicalRecordService medicalRecordService;

    @GetMapping("/")
    public String home(Model model) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalPatients", medicalRecordService.getTotalPatients());
        stats.put("totalTreatments", medicalRecordService.getTotalTreatments());
        stats.put("proceduresCount", medicalRecordService.getAllMedicalRecords().size());
        stats.put("therapiesCount", 0);
        stats.put("surgeriesCount", 0);

        model.addAttribute("title", "Главная");
        model.addAttribute("stats", stats);
        model.addAttribute("recentRecords", medicalRecordService.getAllMedicalRecords());

        return "index";
    }
}