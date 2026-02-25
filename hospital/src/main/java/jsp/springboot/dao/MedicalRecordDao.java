package jsp.springboot.dao;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.springboot.entity.Doctor;
import jsp.springboot.entity.MedicalRecord;
import jsp.springboot.entity.Patient;
import jsp.springboot.repository.MedicalRecordRepository;

@Repository
public class MedicalRecordDao {
	@Autowired
	private MedicalRecordRepository medicalRecordRepository;
	
	public MedicalRecord createRecord(MedicalRecord medicalRecord) {
		return medicalRecordRepository.save(medicalRecord);
	}
	
	public List<MedicalRecord> fetchAllRecord(){
		return medicalRecordRepository.findAll();
	}

	public Optional<MedicalRecord> fetchMedicalRecordById(Long id){
		return medicalRecordRepository.findById(id);
	}
	
	public List<MedicalRecord> fetchRecordByPatientId(Long patientId){
		return medicalRecordRepository.findByPatientPatientId(patientId);
	}
	
	public List<MedicalRecord> fetchMedicalRecordByDoctorId(Long doctorId){
		return medicalRecordRepository.findByDoctorDoctorId(doctorId);
    }
	
	public List<MedicalRecord> fetchByDoctorAndPatient(Doctor doctor, Patient patient){
	    return medicalRecordRepository.findByDoctorAndPatient(doctor, patient);
	}
	
	public List<MedicalRecord> fetchByVisitDate(LocalDate visitDate){
	    return medicalRecordRepository.findByVisitDate(visitDate);
	}
	
	
}
