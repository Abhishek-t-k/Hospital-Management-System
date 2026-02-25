package jsp.springboot.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.springboot.entity.Doctor;
import jsp.springboot.entity.MedicalRecord;
import jsp.springboot.entity.Patient;

public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {
	
	List<MedicalRecord> findByPatientPatientId(Long patientId);
	
	List<MedicalRecord> findByDoctorDoctorId(Long doctorId);
	
	List<MedicalRecord> findByDoctorAndPatient(Doctor doctor, Patient patient);
	
	List<MedicalRecord> findByVisitDate(LocalDate visitDate);
}
