package jsp.springboot.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jsp.springboot.dao.MedicalRecordDao;
import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Appointment;
import jsp.springboot.entity.MedicalRecord;
import jsp.springboot.enums.AppointmentStatus;
import jsp.springboot.exception.AppointmentNotCompletedException;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.repository.AppointmentRepository;


@Service
public class MedicalRecordService {
	@Autowired
	private MedicalRecordDao medicalRecordDao;
	
	
	@Autowired
	private AppointmentRepository appointmentRepository;
	
	public ResponseEntity<ResponseStructure<MedicalRecord>> createRecord(MedicalRecord record,Long appointmentId){
		Optional<Appointment> opt=appointmentRepository.findById(appointmentId);
		if(opt.isPresent()) {
			Appointment appointment=opt.get(); 
			 if(appointment.getStatus() != AppointmentStatus.COMPLETED){
		            throw new AppointmentNotCompletedException("Medical record can be created only after appointment completion");
		        }
			    record.setDoctor(appointment.getDoctor());
				record.setPatient(appointment.getPatient());
				
				ResponseStructure<MedicalRecord> response = new ResponseStructure<>();
		        response.setStatusCode(HttpStatus.CREATED.value());
		        response.setMessage("Medical record created after appointment completion");
		        response.setData(medicalRecordDao.createRecord(record));
		        return new ResponseEntity<ResponseStructure<MedicalRecord>>(response, HttpStatus.CREATED);
		}
		else{
		     throw new IdNotFoundException("Appointment Not Found");
		    }
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> fetchAllRecord(){
		ResponseStructure<List<MedicalRecord>> response = new ResponseStructure<List<MedicalRecord>>();
		response.setStatusCode(HttpStatus.CREATED.value());
        response.setMessage("Found All MedicalRecord");
        response.setData(medicalRecordDao.fetchAllRecord());
        return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(response, HttpStatus.CREATED);
	}

	
	public ResponseEntity<ResponseStructure<MedicalRecord>> fetchRecordById(Long id){
		ResponseStructure<MedicalRecord> response=new ResponseStructure<MedicalRecord>();
		Optional<MedicalRecord> opt=medicalRecordDao.fetchMedicalRecordById(id);
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
	        response.setMessage("Medical Record Found");
	        response.setData(opt.get());
	        return new ResponseEntity<ResponseStructure<MedicalRecord>>(response,HttpStatus.OK);
		}
		else{
		     throw new IdNotFoundException("Medical Record Id Does Not Exist in DB");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> fetchRecordByPatientId(Long patientId){
		ResponseStructure<List<MedicalRecord>> response=new ResponseStructure<List<MedicalRecord>>();
		List<MedicalRecord> record=medicalRecordDao.fetchRecordByPatientId(patientId);
		if(record.isEmpty()) {
			  throw new IdNotFoundException("No Medical Records Found For This Patient");
		}
		else {
			  response.setStatusCode(HttpStatus.OK.value());
			  response.setMessage("Medical Records Found");
			  response.setData(record);
			  return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(response,HttpStatus.OK);
		}
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>>fetchMedicalRecordByDoctor(Long doctorId){
	    ResponseStructure<List<MedicalRecord>> response = new ResponseStructure<>();
	    List<MedicalRecord> records = medicalRecordDao.fetchMedicalRecordByDoctorId(doctorId);
	    if(records.isEmpty()){
	        throw new IdNotFoundException("No Medical Records Found For This Doctor");
	    }
	    else {
	    	response.setStatusCode(HttpStatus.OK.value());
	 	    response.setMessage("Medical Records Found");
	 	    response.setData(records);
	 	    return new ResponseEntity<>(response, HttpStatus.OK);
	    }
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> fetchRecordByAppointmentId(Long appointmentId){
	    Optional<Appointment> appointmentOpt = appointmentRepository.findById(appointmentId);
	    if(appointmentOpt.isEmpty()){
	        throw new IdNotFoundException("Appointment not found");
	    }
	    Appointment appointment = appointmentOpt.get();
	    List<MedicalRecord> records = medicalRecordDao.fetchByDoctorAndPatient(appointment.getDoctor(),appointment.getPatient());
	    if(records.isEmpty()){
	        throw new IdNotFoundException("Medical record not found");
	    }
	    ResponseStructure<List<MedicalRecord>> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Medical record fetched successfully");
	    response.setData(records);
	    return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> fetchRecordByVisitDate(LocalDate visitDate){
	    List<MedicalRecord> records = medicalRecordDao.fetchByVisitDate(visitDate);
	    if(records.isEmpty()){
	        throw new IdNotFoundException("No medical records found on " + visitDate);
	    }
	    ResponseStructure<List<MedicalRecord>> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Medical records fetched successfully");
	    response.setData(records);
	    return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
}
