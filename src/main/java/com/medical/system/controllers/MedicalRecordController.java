package com.medical.system.controllers;

import com.medical.system.entities.*;
import com.medical.system.services.MedicalRecordService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Optional;

@Controller
@RequestMapping("/medical-records")
public class MedicalRecordController {

    @Autowired
    private MedicalRecordService medicalRecordService;

    @GetMapping
    public String getAllMedicalRecords(Model model) {
        model.addAttribute("title", "Медицинские карты");
        model.addAttribute("medicalRecords", medicalRecordService.getAllMedicalRecords());
        model.addAttribute("activeTreatments", medicalRecordService.getTotalTreatments());
        return "medical-records/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("title", "Новая медицинская карта");
        model.addAttribute("medicalRecord", new MedicalRecord());
        return "medical-records/create";
    }

    @PostMapping
    public String createMedicalRecord(@Valid @ModelAttribute MedicalRecord medicalRecord,
                                      BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("title", "Новая медицинская карта");
            return "medical-records/create";
        }

        if (medicalRecord.getTreatmentHistory() == null) {
            TreatmentHistory history = new TreatmentHistory("HIST-" + medicalRecord.getRecordNumber());
            medicalRecord.setTreatmentHistory(history);
            history.setMedicalRecord(medicalRecord);
        }

        medicalRecordService.saveMedicalRecord(medicalRecord);
        return "redirect:/medical-records";
    }

    @GetMapping("/{id}")
    public String viewMedicalRecord(@PathVariable Long id, Model model) {
        Optional<MedicalRecord> recordOpt = medicalRecordService.getMedicalRecordById(id);
        if (recordOpt.isPresent()) {
            model.addAttribute("title", "Карта пациента");
            model.addAttribute("medicalRecord", recordOpt.get());
            // Убрали создание абстрактного объекта Treatment
            return "medical-records/view";
        }
        return "redirect:/medical-records";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<MedicalRecord> recordOpt = medicalRecordService.getMedicalRecordById(id);
        if (recordOpt.isPresent()) {
            model.addAttribute("title", "Редактирование карты");
            model.addAttribute("medicalRecord", recordOpt.get());
            return "medical-records/edit";
        }
        return "redirect:/medical-records";
    }

    @PostMapping("/{id}/edit")
    public String updateMedicalRecord(@PathVariable Long id,
                                      @Valid @ModelAttribute MedicalRecord medicalRecord,
                                      BindingResult result) {
        if (result.hasErrors()) {
            return "medical-records/edit";
        }

        medicalRecord.setId(id);
        medicalRecordService.saveMedicalRecord(medicalRecord);
        return "redirect:/medical-records/" + id;
    }

    @PostMapping("/{id}/delete")
    public String deleteMedicalRecord(@PathVariable Long id) {
        medicalRecordService.deleteMedicalRecord(id);
        return "redirect:/medical-records";
    }

    @GetMapping("/{id}/add-procedure")
    public String showAddProcedureForm(@PathVariable Long id, Model model) {
        Procedure procedure = new Procedure();
        procedure.setDate(LocalDate.now());
        model.addAttribute("title", "Добавить процедуру");
        model.addAttribute("procedure", procedure);
        model.addAttribute("recordId", id);
        return "medical-records/add-procedure";
    }

    @PostMapping("/{id}/add-procedure")
    public String addProcedure(@PathVariable Long id,
                               @Valid @ModelAttribute Procedure procedure,
                               BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("title", "Добавить процедуру");
            model.addAttribute("recordId", id);
            return "medical-records/add-procedure";
        }

        medicalRecordService.addTreatmentToRecord(id, procedure);
        return "redirect:/medical-records/" + id;
    }

    @GetMapping("/{id}/add-drug-therapy")
    public String showAddDrugTherapyForm(@PathVariable Long id, Model model) {
        DrugTherapy drugTherapy = new DrugTherapy();
        drugTherapy.setDate(LocalDate.now());
        model.addAttribute("title", "Добавить терапию");
        model.addAttribute("drugTherapy", drugTherapy);
        model.addAttribute("recordId", id);
        return "medical-records/add-drug-therapy";
    }

    @PostMapping("/{id}/add-drug-therapy")
    public String addDrugTherapy(@PathVariable Long id,
                                 @Valid @ModelAttribute DrugTherapy drugTherapy,
                                 BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("title", "Добавить терапию");
            model.addAttribute("recordId", id);
            return "medical-records/add-drug-therapy";
        }

        medicalRecordService.addTreatmentToRecord(id, drugTherapy);
        return "redirect:/medical-records/" + id;
    }

    @GetMapping("/{id}/add-surgery")
    public String showAddSurgeryForm(@PathVariable Long id, Model model) {
        Surgery surgery = new Surgery();
        surgery.setDate(LocalDate.now());
        model.addAttribute("title", "Добавить операцию");
        model.addAttribute("surgery", surgery);
        model.addAttribute("recordId", id);
        return "medical-records/add-surgery";
    }

    @PostMapping("/{id}/add-surgery")
    public String addSurgery(@PathVariable Long id,
                             @Valid @ModelAttribute Surgery surgery,
                             BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("title", "Добавить операцию");
            model.addAttribute("recordId", id);
            return "medical-records/add-surgery";
        }

        medicalRecordService.addTreatmentToRecord(id, surgery);
        return "redirect:/medical-records/" + id;
    }

    @PostMapping("/treatment/{treatmentId}/delete")
    public String deleteTreatment(@PathVariable Long treatmentId,
                                  @RequestParam Long recordId) {
        medicalRecordService.removeTreatment(treatmentId);
        return "redirect:/medical-records/" + recordId;
    }
}