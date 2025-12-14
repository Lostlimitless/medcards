package com.medical.system.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/treatments")
public class TreatmentController {

    @GetMapping
    public String getAllTreatments(Model model) {
        model.addAttribute("title", "Виды лечения");
        return "treatments/list";
    }

    @GetMapping("/procedure/{id}/edit")
    public String editProcedureForm(@PathVariable Long id, Model model) {
        model.addAttribute("title", "Редактирование процедуры");
        return "treatments/edit-procedure";
    }

    @GetMapping("/drug-therapy/{id}/edit")
    public String editDrugTherapyForm(@PathVariable Long id, Model model) {
        model.addAttribute("title", "Редактирование терапии");
        return "treatments/edit-drug-therapy";
    }

    @GetMapping("/surgery/{id}/edit")
    public String editSurgeryForm(@PathVariable Long id, Model model) {
        model.addAttribute("title", "Редактирование операции");
        return "treatments/edit-surgery";
    }
}