package com.medical.system.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "treatment_histories")
public class TreatmentHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Номер истории не может быть пустым")
    @Column(name = "history_number", unique = true, nullable = false)
    private String historyNumber;

    @OneToMany(mappedBy = "treatmentHistory", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Treatment> treatments = new ArrayList<>();

    @OneToOne(mappedBy = "treatmentHistory")
    private MedicalRecord medicalRecord;

    public TreatmentHistory() {}

    public TreatmentHistory(String historyNumber) {
        this.historyNumber = historyNumber;
    }

    public void addTreatment(Treatment treatment) {
        treatments.add(treatment);
        treatment.setTreatmentHistory(this);
    }

    public void removeTreatment(Treatment treatment) {
        treatments.remove(treatment);
        treatment.setTreatmentHistory(null);
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getHistoryNumber() { return historyNumber; }
    public void setHistoryNumber(String historyNumber) { this.historyNumber = historyNumber; }

    public List<Treatment> getTreatments() { return treatments; }
    public void setTreatments(List<Treatment> treatments) { this.treatments = treatments; }

    public MedicalRecord getMedicalRecord() { return medicalRecord; }
    public void setMedicalRecord(MedicalRecord medicalRecord) { this.medicalRecord = medicalRecord; }
}