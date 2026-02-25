package jsp.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Patient;
import jsp.springboot.service.PatientService;

@RestController
@RequestMapping("/api/patient")
public class PatientController {
	@Autowired
	private PatientService patientService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Patient>> registerPatient(@RequestBody Patient patient){
		return patientService.RegisterPatient(patient);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Patient>>> getAllPatient(){
		return patientService.fetchAllPatient();
	}

	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Patient>> getPatientById(@PathVariable Long id){
		return patientService.fetchPatientById(id);
	}
	
	@GetMapping("/phone/{phone}")
	public ResponseEntity<ResponseStructure<Patient>> getPatientByPhoneNumber(@PathVariable Long phone){
		return patientService.fetchPatientByPhoneNumber(phone);
	}
	
	
	@GetMapping("/agegraterthan/{age}")
	public ResponseEntity<ResponseStructure<List<Patient>>> getPatientByAgeGraterThan(@PathVariable int age){
		return patientService.fetchPatientByAgeGraterThan(age);
	}
	
	@GetMapping("/appointment/{appointmentId}")
	public ResponseEntity<ResponseStructure<Patient>> getPatientByAppointmentid(@PathVariable Long appointmentId){
		return patientService.fetchPatientByAppointment(appointmentId);
	}
	
	@GetMapping("/record/{recordId}")
	public ResponseEntity<ResponseStructure<Patient>> getPatientByMedicalRecord(@PathVariable Long recordId){
		return patientService.fetchPatientByMedicalRecordId(recordId);
	}
	
	@PutMapping("/update")
	public ResponseEntity<ResponseStructure<Patient>> updatePatientInFo(@RequestBody Patient patient){
		return patientService.updatePatientInFo(patient);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ResponseStructure<String>> DeletePatient(@PathVariable Long id){
		return patientService.deletePatientInFo(id);
	}
	
	
}
