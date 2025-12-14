package com.medical.system.repositories;

import com.medical.system.entities.Treatment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TreatmentRepository extends JpaRepository<Treatment, Long> {

    List<Treatment> findByResponsibleDoctor(String responsibleDoctor);
    List<Treatment> findByDateBetween(LocalDate startDate, LocalDate endDate);
    List<Treatment> findByDiagnosisContainingIgnoreCase(String diagnosis);

    @Query("SELECT t FROM Treatment t WHERE TYPE(t) = :type")
    List<Treatment> findByTreatmentType(@Param("type") Class<?> type);

    @Query("SELECT t FROM Treatment t WHERE t.treatmentHistory.id = :historyId")
    List<Treatment> findByTreatmentHistoryId(@Param("historyId") Long historyId);
}