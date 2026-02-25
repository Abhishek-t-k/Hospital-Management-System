package jsp.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jsp.springboot.dao.PrescriptionDao;
import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.MedicalRecord;
import jsp.springboot.entity.Prescription;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.ResourceAlreadyExistsException;
import jsp.springboot.repository.MedicalRecordRepository;
import jsp.springboot.repository.PrescriptionRepository;

@Service
public class PrescriptionService {
	@Autowired
	private PrescriptionDao prescriptionDao;
	
	@Autowired
	private PrescriptionRepository prescriptionRepository;
	
	@Autowired
	private MedicalRecordRepository medicalRecordRepository;
	
	public ResponseEntity<ResponseStructure<Prescription>> createPrescription(Prescription prescription,Long recordId){
		Optional<MedicalRecord> opt=medicalRecordRepository.findById(recordId);
		if(opt.isPresent()) {
			MedicalRecord record=opt.get();
			if(prescriptionRepository.existsByMedicalRecord(record)) {
				throw new ResourceAlreadyExistsException("Prescription already exists for this medical record");
			}
			prescription.setMedicalRecord(record);
			ResponseStructure<Prescription> response = new ResponseStructure<>();
		    response.setStatusCode(HttpStatus.CREATED.value());
		    response.setMessage("Prescription created successfully");
		    response.setData(prescriptionDao.createPrescription(prescription));
		    return new ResponseEntity<ResponseStructure<Prescription>>(response,HttpStatus.CREATED);
		}
		 else{
		    throw new IdNotFoundException("Medical record not found");
		    }
	}
	
	public ResponseEntity<ResponseStructure<List<Prescription>>> fetchAllPrescriptions(){
	    ResponseStructure<List<Prescription>> response = new ResponseStructure<>();
	    List<Prescription> prescriptions = prescriptionDao.fetchAllPrescriptions();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("All prescriptions fetched successfully");
	    response.setData(prescriptions);
	    return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Prescription>> fetchPrescriptionById(Long id){
	    ResponseStructure<Prescription> response = new ResponseStructure<>();
	    Optional<Prescription> opt = prescriptionDao.fetchPrescriptionById(id);
	    if(opt.isPresent()){
	        response.setStatusCode(HttpStatus.OK.value());
	        response.setMessage("Prescription fetched successfully");
	        response.setData(opt.get());
	        return new ResponseEntity<>(response, HttpStatus.OK);
	    }
	    else{
	        throw new IdNotFoundException("Prescription Id not found");
	    }
	}
	
	public ResponseEntity<ResponseStructure<Prescription>> fetchPrescriptionByRecordId(Long recordId){
	    ResponseStructure<Prescription> response = new ResponseStructure<>();
	    Optional<Prescription> opt = prescriptionDao.fetchByMedicalRecordId(recordId);
	    if(opt.isPresent()){
	        response.setStatusCode(HttpStatus.OK.value());
	        response.setMessage("Prescription fetched successfully");
	        response.setData(opt.get());
	        return new ResponseEntity<>(response, HttpStatus.OK);
	    }
	    else{
	        throw new IdNotFoundException("Prescription not found for this medical record");
	    }
	}

	public ResponseEntity<ResponseStructure<List<Prescription>>> fetchPrescriptionByPatient(Long patientId){
	    ResponseStructure<List<Prescription>> response = new ResponseStructure<>();
	    List<Prescription> prescriptions = prescriptionDao.fetchByPatientId(patientId);
	    if(prescriptions.isEmpty()){
	        throw new IdNotFoundException("No prescriptions found for this patient");
	    }
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Prescriptions fetched successfully");
	    response.setData(prescriptions);
	    return new ResponseEntity<>(response, HttpStatus.OK);
	}
}

