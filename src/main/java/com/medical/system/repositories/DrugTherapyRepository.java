package com.medical.system.repositories;

import com.medical.system.entities.DrugTherapy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DrugTherapyRepository extends JpaRepository<DrugTherapy, Long> {

    List<DrugTherapy> findByMedicineContainingIgnoreCase(String medicineName);
    List<DrugTherapy> findByRegimen(String regimen);
}