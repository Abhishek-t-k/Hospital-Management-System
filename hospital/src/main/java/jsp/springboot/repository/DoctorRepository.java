package jsp.springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jsp.springboot.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
	List<Doctor> findDoctorBySpecialization(String spec);
	List<Doctor> findByDepartmentDepartmentId(Long departmentId);
	@Query("SELECT DISTINCT a.doctor FROM Appointment a WHERE a.patient.patientId = :patientId")
	List<Doctor> findDoctorsByPatientId(@Param("patientId") Long patientId);
	
	List<Doctor> findByAppointmentsAppointmentId(Long appointmentId);

	List<Doctor> findByAvailableDaysContaining(String day);
}

