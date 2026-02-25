package jsp.springboot.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jsp.springboot.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
	Optional<Patient>  findByPhone(Long phone);
	
	@Query("SELECT p FROM Patient p WHERE p.age > :age")
	List<Patient> getPatientsAboveAge(@Param("age") int age);
	
	@Query("SELECT a.patient FROM Appointment a WHERE a.appointmentId = :appointmentId")
	Optional<Patient> findPatientByAppointmentId(@Param("appointmentId") Long appointmentId);

	@Query("SELECT m.patient FROM MedicalRecord m WHERE m.recordId = :recordId")
	Optional<Patient> findPatientByMedicalRecordId(@Param("recordId") Long recordId);
	
}
