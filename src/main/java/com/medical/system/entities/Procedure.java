package com.medical.system.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

@Entity
@Table(name = "procedures")
@DiscriminatorValue("PROCEDURE")
public class Procedure extends Treatment {

    @NotBlank(message = "Описание процедуры не может быть пустым")
    @Column(columnDefinition = "TEXT")
    private String description;

    @NotBlank(message = "Тип процедуры не может быть пустым")
    @Column(name = "procedure_type")
    private String procedureType;

    public Procedure() {}

    public Procedure(LocalDate date, String diagnosis, String responsibleDoctor,
                     String description, String procedureType) {
        super(date, diagnosis, responsibleDoctor);
        this.description = description;
        this.procedureType = procedureType;
    }

    // Getters and Setters
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getProcedureType() { return procedureType; }
    public void setProcedureType(String procedureType) { this.procedureType = procedureType; }
}