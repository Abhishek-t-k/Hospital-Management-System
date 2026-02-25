package jsp.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jsp.springboot.dao.PatientDao;
import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Patient;
import jsp.springboot.exception.IdNotFoundException;

@Service
public class PatientService {
	@Autowired
	private PatientDao patientDao;
	
	public ResponseEntity<ResponseStructure<Patient>> RegisterPatient(Patient  patient){
		ResponseStructure<Patient>  response=new ResponseStructure<Patient>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Patient Record Save Successfull...!");
		response.setData(patientDao.RegisterPatient(patient));
		return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Patient>>> fetchAllPatient(){
		ResponseStructure<List<Patient>> response=new ResponseStructure<List<Patient>>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Found All Patient Record");
		response.setData(patientDao.fetchAllPatient());
		return new ResponseEntity<ResponseStructure<List<Patient>>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<Patient>> fetchPatientById(Long id){
		ResponseStructure<Patient> response=new ResponseStructure<Patient>();
		Optional<Patient> opt=patientDao.fetchPatientById(id);
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Found Patient By Id");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Id Does not Exist in DB");
		}
	}
	
	public ResponseEntity<ResponseStructure<Patient>> fetchPatientByPhoneNumber(Long phone){
		ResponseStructure<Patient> response=new ResponseStructure<Patient>();
		Optional<Patient> opt=patientDao.fetchPatientByPhoneNumber(phone);
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Found patient By Phone Number");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Phone Number Does not Exist in DB");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Patient>>> fetchPatientByAgeGraterThan(int age){
		ResponseStructure<List<Patient>> response=new ResponseStructure<List<Patient>>();
		List<Patient> patient=patientDao.fetchPatientsByAgeIsGraterThan(age);
		if(patient.isEmpty()) {
			throw new IdNotFoundException("Age Does not Exist in DB");
		}
		else {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Found patient By age >"+age);
			response.setData(patient);
			return new ResponseEntity<ResponseStructure<List<Patient>>>(response,HttpStatus.OK);
		}
	}
	
	public ResponseEntity<ResponseStructure<Patient>> fetchPatientByAppointment(Long appointmentId){
		ResponseStructure<Patient> response=new ResponseStructure<Patient>();
		Optional<Patient> opt=patientDao.fetchPatientByAppointment(appointmentId);
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Found Patient By AppointmentId");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("AppointmentId Does not Exist in DB");
		}
	}
	
	public ResponseEntity<ResponseStructure<Patient>> fetchPatientByMedicalRecordId(Long recordId){
		ResponseStructure<Patient> response=new ResponseStructure<Patient>();
		Optional<Patient> opt=patientDao.fetchPatientByMedicalRecordId(recordId);
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Found patient By RecordId");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("MedicalRecordId Does not Exist in DB");
		}
	}
	
	public ResponseEntity<ResponseStructure<Patient>> updatePatientInFo(Patient patient){
		ResponseStructure<Patient> response=new ResponseStructure<Patient>();
		if(patient.getPatientId()==null) {
			response.setStatusCode(HttpStatus.BAD_REQUEST.value());
			response.setMessage("Id must be provided");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.BAD_REQUEST);
		}
		Optional<Patient> opt=patientDao.fetchPatientById(patient.getPatientId());
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctor Record Updated");
			response.setData(patientDao.updatePatientInFo(patient));
			return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Id Does not Exist in DB");
		}
	}
	
	public ResponseEntity<ResponseStructure<String>> deletePatientInFo(Long id) {
		ResponseStructure<String> response=new ResponseStructure<String>();
		Optional<Patient> opt= patientDao.fetchPatientById(id);
		if(opt.isPresent()) {
			patientDao.deletePatientInFo(opt.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Patient Deleted Successfully");
			response.setData("Deleted");
			return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Id Does not Exist in DB");
		}
	}
	
	
	
}
