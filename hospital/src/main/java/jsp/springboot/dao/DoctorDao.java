package jsp.springboot.dao;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.springboot.entity.Doctor;
import jsp.springboot.repository.DoctorRepository;

@Repository
public class DoctorDao {
	@Autowired
	private DoctorRepository doctorRepository;
	
	public Doctor addDoctor(Doctor doctor) {
		return doctorRepository.save(doctor);
	}
	
	public List<Doctor> fetchAllDoctor(){
		return doctorRepository.findAll();
	}
	
	public Optional<Doctor> fetchDoctorById(Long id){
		return doctorRepository.findById(id);
	}
	
	public List<Doctor> fetchDoctorBySpecialization(String spec){
		return doctorRepository.findDoctorBySpecialization(spec);
	}
	
	public List<Doctor> fetchDoctorsByDepartmentId(Long departmentId){
	    return doctorRepository.findByDepartmentDepartmentId(departmentId);
	}

	public List<Doctor> fetchDoctorsByPatientId(Long patientId){
	    return doctorRepository.findDoctorsByPatientId(patientId);
	}
	
	public List<Doctor> fetchDoctorByAppointmentId(Long appointmentId) {
	     return doctorRepository.findByAppointmentsAppointmentId(appointmentId);
	}
	
	public List<Doctor> fetchDoctorByAvailableDay(String day){
		return doctorRepository.findByAvailableDaysContaining(day);
	}
	
	public Doctor updateDoctorInFo(Doctor doctor) {
		return doctorRepository.save(doctor);
	}

	public void deleteDoctor(Doctor doctor) {
		doctorRepository.delete(doctor);
	}
	
}
