package jsp.springboot.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.springboot.entity.MedicalRecord;
import jsp.springboot.entity.Prescription;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
	boolean existsByMedicalRecord(MedicalRecord medicalRecord);
	
	Optional<Prescription> findByMedicalRecordRecordId(Long recordId);
	
	List<Prescription> findByMedicalRecordPatientPatientId(Long patientId);
	
}
