package jsp.springboot.dao;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.springboot.entity.Appointment;
import jsp.springboot.enums.AppointmentStatus;
import jsp.springboot.repository.AppointmentRepository;

@Repository
public class AppointmentDao {
	
	@Autowired
	private AppointmentRepository appointmentRepository;
	
	public Appointment BookAppointment(Appointment appointment) {
		return appointmentRepository.save(appointment);
	}
	
	public List<Appointment> fetchAllAppointments(){
		return appointmentRepository.findAll();
	}
	
	public Optional<Appointment> fetchAppointmentById(Long id){
		return appointmentRepository.findById(id);
	}
	
	public List<Appointment> fetchAppointmentByDate(LocalDate date){
		return appointmentRepository.findByAppointmentDate(date);
	}
	
	public List<Appointment> fetchAppointmentByDoctorId(Long doctorId){
		return appointmentRepository.findByDoctorDoctorId(doctorId);
	}
	
	public List<Appointment> fetchAppointmentByPatientId(Long patientId){
		return appointmentRepository.findByPatientPatientId(patientId);
	}
	
	public List<Appointment> fetchAppointmentByStatus(AppointmentStatus status){
		return appointmentRepository.findByStatus(status);
	}
	
	public Appointment cancelAppointment(Appointment appointment) {
		return appointmentRepository.save(appointment);
	}
	
	public Appointment updateAppointmentStatus(Appointment appointment) {
		return appointmentRepository.save(appointment);
	}
	
}
