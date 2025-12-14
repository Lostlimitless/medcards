package com.medical.system.repositories;

import com.medical.system.entities.MedicalRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {

    Optional<MedicalRecord> findByRecordNumber(String recordNumber);
    Optional<MedicalRecord> findByInsurancePolicy(String insurancePolicy);
    List<MedicalRecord> findByAttendingPhysician(String attendingPhysician);
    List<MedicalRecord> findByDepartment(String department);

    // Убрали сложный запрос с JOIN FETCH - он может вызывать проблемы
}