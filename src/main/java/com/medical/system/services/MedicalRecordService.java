package com.medical.system.services;

import com.medical.system.entities.*;
import com.medical.system.repositories.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MedicalRecordService {

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Autowired
    private TreatmentHistoryRepository treatmentHistoryRepository;

    @Autowired
    private TreatmentRepository treatmentRepository;

    @Autowired
    private ProcedureRepository procedureRepository;

    @Autowired
    private DrugTherapyRepository drugTherapyRepository;

    @Autowired
    private SurgeryRepository surgeryRepository;

    public List<MedicalRecord> getAllMedicalRecords() {
        return medicalRecordRepository.findAll();
    }

    public Optional<MedicalRecord> getMedicalRecordById(Long id) {
        return medicalRecordRepository.findById(id); // Упростили, так как нет метода findByIdWithDetails
    }

    public MedicalRecord saveMedicalRecord(MedicalRecord medicalRecord) {
        return medicalRecordRepository.save(medicalRecord);
    }

    public void deleteMedicalRecord(Long id) {
        medicalRecordRepository.deleteById(id);
    }

    public Treatment addTreatmentToRecord(Long recordId, Treatment treatment) {
        Optional<MedicalRecord> recordOpt = medicalRecordRepository.findById(recordId);
        if (recordOpt.isPresent()) {
            MedicalRecord record = recordOpt.get();

            if (record.getTreatmentHistory() == null) {
                TreatmentHistory history = new TreatmentHistory("HIST-" + record.getRecordNumber());
                record.setTreatmentHistory(history);
                history.setMedicalRecord(record);
            }

            treatment.setTreatmentHistory(record.getTreatmentHistory());
            Treatment savedTreatment;

            // Сохраняем в зависимости от типа лечения
            if (treatment instanceof Procedure) {
                savedTreatment = procedureRepository.save((Procedure) treatment);
            } else if (treatment instanceof DrugTherapy) {
                savedTreatment = drugTherapyRepository.save((DrugTherapy) treatment);
            } else if (treatment instanceof Surgery) {
                savedTreatment = surgeryRepository.save((Surgery) treatment);
            } else {
                savedTreatment = treatmentRepository.save(treatment);
            }

            return savedTreatment;
        }
        throw new RuntimeException("Medical record not found with id: " + recordId);
    }

    public void removeTreatment(Long treatmentId) {
        treatmentRepository.deleteById(treatmentId);
    }

    public Procedure saveProcedure(Procedure procedure) {
        return procedureRepository.save(procedure);
    }

    public DrugTherapy saveDrugTherapy(DrugTherapy drugTherapy) {
        return drugTherapyRepository.save(drugTherapy);
    }

    public Surgery saveSurgery(Surgery surgery) {
        return surgeryRepository.save(surgery);
    }

    public List<MedicalRecord> searchByDoctor(String doctorName) {
        return medicalRecordRepository.findByAttendingPhysician(doctorName);
    }

    public List<MedicalRecord> searchByDepartment(String department) {
        return medicalRecordRepository.findByDepartment(department);
    }

    public Optional<MedicalRecord> findByRecordNumber(String recordNumber) {
        return medicalRecordRepository.findByRecordNumber(recordNumber);
    }

    public long getTotalPatients() {
        return medicalRecordRepository.count();
    }

    public long getTotalTreatments() {
        return treatmentRepository.count();
    }
}