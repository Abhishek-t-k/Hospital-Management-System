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
import jsp.springboot.entity.Doctor;
import jsp.springboot.service.DoctorService;

@RestController
@RequestMapping("/api/doctor")
public class DoctorController {
	@Autowired
	private DoctorService doctorService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Doctor>> addDoctor(@RequestBody Doctor doctor) {
		return doctorService.addDoctor(doctor);
	}

	@GetMapping
	public ResponseEntity<ResponseStructure<List<Doctor>>> getAllDoctor(){
		return doctorService.getAllDoctor();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Doctor>> getDoctorById(@PathVariable Long id){
		return doctorService.getDoctorById(id);
	}
	
	@GetMapping("/specialization/{spec}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorBySpecialization(@PathVariable String spec){
		return doctorService.getDoctorBySpecialization(spec);
	}
	
	@GetMapping("/department/{departmentId}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorsByDepartment(@PathVariable Long departmentId){
	    return doctorService.getDoctorsByDepartmentId(departmentId);
	}

	@GetMapping("/patient/{patientId}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorsByPatient(@PathVariable Long patientId){
	    return doctorService.getDoctorsByPatient(patientId);
	}
	
	@GetMapping("/appointment/{appointmentId}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorByAppointment(@PathVariable Long appointmentId) {
	    return doctorService.getDoctorByAppointmentId(appointmentId);
	}

	@GetMapping("/available/{day}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorByAvailableDay(@PathVariable String day) {
		return doctorService.getDoctorByAvailableDays(day);
	}

	@PutMapping("/update")
	public ResponseEntity<ResponseStructure<Doctor>> updateDoctorInFo(@RequestBody Doctor doctor){
		return doctorService.updateDoctorInFo(doctor);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteDoctor(@PathVariable Long id){
		return doctorService.deleteDoctor(id);
	}
}
