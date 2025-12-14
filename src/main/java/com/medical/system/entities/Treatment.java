package com.medical.system.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "treatments")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "treatment_type", discriminatorType = DiscriminatorType.STRING)
public abstract class Treatment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Дата не может быть пустой")
    @Column(name = "treatment_date", nullable = false)
    private LocalDate date;

    @NotBlank(message = "Диагноз не может быть пустым")
    @Column(nullable = false)
    private String diagnosis;

    @NotBlank(message = "Ответственный врач не может быть пустым")
    @Column(name = "responsible_doctor", nullable = false)
    private String responsibleDoctor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "treatment_history_id", nullable = false)
    private TreatmentHistory treatmentHistory;

    public Treatment() {}

    public Treatment(LocalDate date, String diagnosis, String responsibleDoctor) {
        this.date = date;
        this.diagnosis = diagnosis;
        this.responsibleDoctor = responsibleDoctor;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    public String getResponsibleDoctor() { return responsibleDoctor; }
    public void setResponsibleDoctor(String responsibleDoctor) { this.responsibleDoctor = responsibleDoctor; }

    public TreatmentHistory getTreatmentHistory() { return treatmentHistory; }
    public void setTreatmentHistory(TreatmentHistory treatmentHistory) { this.treatmentHistory = treatmentHistory; }
}