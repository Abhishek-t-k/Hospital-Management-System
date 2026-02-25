package jsp.springboot.controller;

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
import jsp.springboot.entity.Prescription;
import jsp.springboot.service.PrescriptionService;

@RestController
@RequestMapping("/api/prescription")
public class PrescriptionController {
	@Autowired
	private PrescriptionService prescriptionService;
	
	@PostMapping("/save/{recordId}")
	public ResponseEntity<ResponseStructure<Prescription>> createPrescription(@RequestBody Prescription prescription,@PathVariable Long recordId){
		return prescriptionService.createPrescription(prescription, recordId);
	}
	
	@GetMapping("/all")
	public ResponseEntity<ResponseStructure<List<Prescription>>> getAllPrescriptions(){
	    return prescriptionService.fetchAllPrescriptions();
	}

	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Prescription>> getPrescriptionById(@PathVariable Long id){
	    return prescriptionService.fetchPrescriptionById(id);
	}
	
	@GetMapping("/record/{recordId}")
	public ResponseEntity<ResponseStructure<Prescription>> getPrescriptionByRecord(@PathVariable Long recordId){
	    return prescriptionService.fetchPrescriptionByRecordId(recordId);
	}
	
	@GetMapping("/patient/{patientId}")
	public ResponseEntity<ResponseStructure<List<Prescription>>> getPrescriptionByPatient(@PathVariable Long patientId){
	    return prescriptionService.fetchPrescriptionByPatient(patientId);
	}
	
}

