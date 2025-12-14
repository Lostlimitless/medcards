package com.medical.system.repositories;

import com.medical.system.entities.Procedure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProcedureRepository extends JpaRepository<Procedure, Long> {

    List<Procedure> findByProcedureType(String procedureType);
    List<Procedure> findByDescriptionContainingIgnoreCase(String keyword);
}