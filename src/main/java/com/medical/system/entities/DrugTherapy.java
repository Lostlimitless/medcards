package com.medical.system.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

@Entity
@Table(name = "drug_therapies")
@DiscriminatorValue("DRUG_THERAPY")
public class DrugTherapy extends Treatment {

    @NotBlank(message = "Название лекарства не может быть пустым")
    private String medicine;

    @NotBlank(message = "Дозировка не может быть пустой")
    private String dosage;

    @NotBlank(message = "Схема приема не может быть пустой")
    private String regimen;

    public DrugTherapy() {}

    public DrugTherapy(LocalDate date, String diagnosis, String responsibleDoctor,
                       String medicine, String dosage, String regimen) {
        super(date, diagnosis, responsibleDoctor);
        this.medicine = medicine;
        this.dosage = dosage;
        this.regimen = regimen;
    }

    // Getters and Setters
    public String getMedicine() { return medicine; }
    public void setMedicine(String medicine) { this.medicine = medicine; }

    public String getDosage() { return dosage; }
    public void setDosage(String dosage) { this.dosage = dosage; }

    public String getRegimen() { return regimen; }
    public void setRegimen(String regimen) { this.regimen = regimen; }
}