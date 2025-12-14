package com.medical.system.repositories;

import com.medical.system.entities.Surgery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SurgeryRepository extends JpaRepository<Surgery, Long> {

    List<Surgery> findByNameContainingIgnoreCase(String name);
    List<Surgery> findByAnesthesia(String anesthesia);
    List<Surgery> findByDurationGreaterThan(int minDuration);
}