package jsp.springboot.controller;

import java.time.LocalDate;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.MedicalRecord;
import jsp.springboot.service.MedicalRecordService;

@RestController
@RequestMapping("/api/medicalrecord")
public class MedicalRecordController {
	@Autowired
	private MedicalRecordService medicalRecordService;
	
	@PostMapping("/save/{appointmentId}")
	public ResponseEntity<ResponseStructure<MedicalRecord>> createRecord(@RequestBody MedicalRecord record,@PathVariable Long appointmentId){
		return medicalRecordService.createRecord(record, appointmentId);
	}
	
	@GetMapping("/all")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getAllMedicalRecord(){
		return medicalRecordService.fetchAllRecord();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<MedicalRecord>> getRecordById(@PathVariable Long id){
		return medicalRecordService.fetchRecordById(id);
	}
	
	@GetMapping("/patient/{patientId}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getRecordByPatientId(@PathVariable Long patientId){
		return medicalRecordService.fetchRecordByPatientId(patientId);
	}
	
	@GetMapping("/doctor/{doctorId}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> fetchMedicalRecordByDoctor(@PathVariable Long doctorId){
	    return medicalRecordService.fetchMedicalRecordByDoctor(doctorId);
	}

	@GetMapping("/appointment/{appointmentId}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getRecordByAppointment(@PathVariable Long appointmentId){
	    return medicalRecordService.fetchRecordByAppointmentId(appointmentId);
	}
	
	@GetMapping("/visitdate/{date}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getRecordByVisitDate(@PathVariable LocalDate date){
	    return medicalRecordService.fetchRecordByVisitDate(date);
	}
	
}
