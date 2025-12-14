package com.medical.system.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

@Entity
@Table(name = "surgeries")
@DiscriminatorValue("SURGERY")
public class Surgery extends Treatment {

    @NotBlank(message = "Название операции не может быть пустым")
    private String name;

    @NotBlank(message = "Тип анестезии не может быть пустым")
    private String anesthesia;

    @Min(value = 1, message = "Длительность должна быть не менее 1 минуты")
    private int duration; // in minutes

    public Surgery() {}

    public Surgery(LocalDate date, String diagnosis, String responsibleDoctor,
                   String name, String anesthesia, int duration) {
        super(date, diagnosis, responsibleDoctor);
        this.name = name;
        this.anesthesia = anesthesia;
        this.duration = duration;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAnesthesia() { return anesthesia; }
    public void setAnesthesia(String anesthesia) { this.anesthesia = anesthesia; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
}