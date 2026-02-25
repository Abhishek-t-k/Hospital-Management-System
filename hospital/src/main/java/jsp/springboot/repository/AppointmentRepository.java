package jsp.springboot.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jsp.springboot.entity.Appointment;
import jsp.springboot.entity.Doctor;
import jsp.springboot.entity.Patient;
import jsp.springboot.enums.AppointmentStatus;

public interface AppointmentRepository extends JpaRepository<Appointment, Long>{
	boolean existsByDoctorAndAppointmentDateTime(Doctor doctor,LocalDateTime appointmentDateTime);

    boolean existsByPatientAndAppointmentDateTime(Patient patient,LocalDateTime appointmentDateTime);
    
    @Query("select a from Appointment a where date(a.appointmentDateTime) = :date")
    List<Appointment> findByAppointmentDate(@Param("date") LocalDate date);
    
    List<Appointment> findByDoctorDoctorId(Long doctorId);
    
    List<Appointment> findByPatientPatientId(Long patientId);
    
    List<Appointment> findByStatus(AppointmentStatus status);
}
