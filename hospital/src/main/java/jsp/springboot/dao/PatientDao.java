package jsp.springboot.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.springboot.entity.Patient;
import jsp.springboot.repository.PatientRepository;

@Repository
public class PatientDao {
	@Autowired
	private PatientRepository patientRepository;
	
	public Patient RegisterPatient(Patient patient) {
		return patientRepository.save(patient);
	}
	
	public List<Patient> fetchAllPatient(){
		return patientRepository.findAll();
	}
	
	public Optional<Patient> fetchPatientById(Long id){
		return patientRepository.findById(id);
	}
	
	public Optional<Patient> fetchPatientByPhoneNumber(Long phone){
		return patientRepository.findByPhone(phone);
	}
	
	public List<Patient> fetchPatientsByAgeIsGraterThan(int age){
		return patientRepository.getPatientsAboveAge(age);
	}
	
	public Optional<Patient> fetchPatientByAppointment(Long appointmentId){
		return patientRepository.findPatientByAppointmentId(appointmentId);
	}
	
	public Optional<Patient> fetchPatientByMedicalRecordId(Long recordId){
		return patientRepository.findPatientByMedicalRecordId(recordId);
	}
	
	public Patient updatePatientInFo(Patient patient) {
		return patientRepository.save(patient);
	}
	
	public void deletePatientInFo(Patient patient) {
	    patientRepository.delete(patient);
	}

	
}
