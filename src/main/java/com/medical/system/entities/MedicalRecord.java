package com.medical.system.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "medical_records")
public class MedicalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Номер карты не может быть пустым")
    @Column(name = "record_number", unique = true, nullable = false)
    private String recordNumber;

    @NotBlank(message = "Страховой полис не может быть пустым")
    @Column(name = "insurance_policy", unique = true, nullable = false)
    private String insurancePolicy;

    @NotBlank(message = "Лечащий врач не может быть пустым")
    @Column(name = "attending_physician", nullable = false)
    private String attendingPhysician;

    @NotBlank(message = "Отделение не может быть пустым")
    @Column(nullable = false)
    private String department;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "treatment_history_id")
    private TreatmentHistory treatmentHistory;

    public MedicalRecord() {}

    public MedicalRecord(String recordNumber, String insurancePolicy,
                         String attendingPhysician, String department) {
        this.recordNumber = recordNumber;
        this.insurancePolicy = insurancePolicy;
        this.attendingPhysician = attendingPhysician;
        this.department = department;
        this.treatmentHistory = new TreatmentHistory("HIST-" + recordNumber);
        this.treatmentHistory.setMedicalRecord(this);
    }

    public void addTreatment(Treatment treatment) {
        if (treatmentHistory == null) {
            treatmentHistory = new TreatmentHistory("HIST-" + recordNumber);
            treatmentHistory.setMedicalRecord(this);
        }
        treatmentHistory.addTreatment(treatment);
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRecordNumber() { return recordNumber; }
    public void setRecordNumber(String recordNumber) { this.recordNumber = recordNumber; }

    public String getInsurancePolicy() { return insurancePolicy; }
    public void setInsurancePolicy(String insurancePolicy) { this.insurancePolicy = insurancePolicy; }

    public String getAttendingPhysician() { return attendingPhysician; }
    public void setAttendingPhysician(String attendingPhysician) { this.attendingPhysician = attendingPhysician; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public TreatmentHistory getTreatmentHistory() { return treatmentHistory; }
    public void setTreatmentHistory(TreatmentHistory treatmentHistory) {
        this.treatmentHistory = treatmentHistory;
        if (treatmentHistory != null) {
            treatmentHistory.setMedicalRecord(this);
        }
    }
}