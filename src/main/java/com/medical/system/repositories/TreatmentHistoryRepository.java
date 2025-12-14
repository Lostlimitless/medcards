package com.medical.system.repositories;

import com.medical.system.entities.TreatmentHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TreatmentHistoryRepository extends JpaRepository<TreatmentHistory, Long> {

    Optional<TreatmentHistory> findByHistoryNumber(String historyNumber);

    @Query("SELECT th FROM TreatmentHistory th LEFT JOIN FETCH th.treatments WHERE th.id = :id")
    Optional<TreatmentHistory> findByIdWithTreatments(@Param("id") Long id);
}