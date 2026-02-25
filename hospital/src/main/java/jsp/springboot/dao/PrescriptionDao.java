package jsp.springboot.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.springboot.entity.Prescription;
import jsp.springboot.repository.PrescriptionRepository;

@Repository
public class PrescriptionDao {
	@Autowired
	private PrescriptionRepository prescriptionRepository;
	
	public Prescription createPrescription(Prescription prescription) {
		return prescriptionRepository.save(prescription);
	}

	public List<Prescription> fetchAllPrescriptions(){
	    return prescriptionRepository.findAll();
	}
	
	public Optional<Prescription> fetchPrescriptionById(Long id){
	    return prescriptionRepository.findById(id);
	}
	
	public Optional<Prescription> fetchByMedicalRecordId(Long recordId){
	    return prescriptionRepository.findByMedicalRecordRecordId(recordId);
	}
	
	public List<Prescription> fetchByPatientId(Long patientId){
	    return prescriptionRepository.findByMedicalRecordPatientPatientId(patientId);
	}
}

