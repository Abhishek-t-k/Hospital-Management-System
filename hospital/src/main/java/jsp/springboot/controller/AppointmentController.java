package jsp.springboot.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Appointment;
import jsp.springboot.enums.AppointmentStatus;
import jsp.springboot.service.AppointmentService;

@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {
	@Autowired
	private AppointmentService appointmentService;
	
	@PostMapping("/book/{doctorId}/{patientId}")
	public ResponseEntity<ResponseStructure<Appointment>> BookAppointment(@RequestBody Appointment appointment,@PathVariable Long doctorId,@PathVariable Long patientId,@RequestParam LocalDateTime dateTime){
		return appointmentService.BookAppointment(appointment, doctorId, patientId, dateTime);
	}
	
	@GetMapping("/all")
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchAllAppointments(){
		return appointmentService.fetchAllAppointment();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Appointment>> fetchAppointmentById(@PathVariable Long id){
		return appointmentService.fetchAppointmentById(id);
	}
	
	@GetMapping("/date/{date}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchAppointmentByDate(@PathVariable LocalDate date){
		return appointmentService.fetchAppointmentByDate(date);
	}

	@GetMapping("/doctor/{doctorId}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchAppointmentByDoctorId(@PathVariable Long doctorId) {
		return appointmentService.fetchAppointmentByDoctorId(doctorId);
	}
	
	@GetMapping("/patient/{patientId}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchAppointmentByPatientId(@PathVariable Long patientId){
		return appointmentService.fetchAppointmentByPatientId(patientId);
	}
	
	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchAppointmentByStatus(@PathVariable AppointmentStatus status){
		return appointmentService.fetchAppointmentByStatus(status);
	}
	
	@PutMapping("/cancel/{id}")
	public ResponseEntity<ResponseStructure<Appointment>> cancelAppointment(@PathVariable Long id){
		return appointmentService.cancelAppointment(id);
	}
	
	@PutMapping("/update-status")
	public ResponseEntity<ResponseStructure<Appointment>> updateAppointmentStatus(@RequestBody Appointment appointment){
		return appointmentService.updateAppointmentStatus(appointment);
	}
	
}
