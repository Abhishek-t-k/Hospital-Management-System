package jsp.springboot.service;

import java.time.LocalDate;
import java.time.LocalDateTime;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import jsp.springboot.dao.AppointmentDao;
import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Appointment;
import jsp.springboot.entity.Doctor;
import jsp.springboot.entity.Patient;
import jsp.springboot.enums.AppointmentStatus;
import jsp.springboot.exception.DoctorAlreadyBookedException;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.PatientAlreadyBookedException;
import jsp.springboot.exception.StatusCompletedException;
import jsp.springboot.repository.AppointmentRepository;
import jsp.springboot.repository.DoctorRepository;
import jsp.springboot.repository.PatientRepository;

@Service
public class AppointmentService {
	@Autowired
	private AppointmentDao appointmentDao;
	
	@Autowired
	private AppointmentRepository appointmentRepository;
	
	@Autowired
	private DoctorRepository doctorRepository;
	
	@Autowired
	private PatientRepository patientRepository;
	
	public ResponseEntity<ResponseStructure<Appointment>> BookAppointment(Appointment appointment,Long doctorId,Long patientId,LocalDateTime dateTime) {
		Optional<Doctor> doctorOpt=doctorRepository.findById(doctorId);
		 if(doctorOpt.isEmpty()){
		        throw new IdNotFoundException("Doctor not found");
		    }
		 Optional<Patient> patientOpt=patientRepository.findById(patientId);
		 if(patientOpt.isEmpty()){
		        throw new IdNotFoundException("Patient not found");
		    }
		 Doctor doctor=doctorOpt.get();
		 Patient patient=patientOpt.get();
		 
		if (appointmentRepository.existsByDoctorAndAppointmentDateTime(doctor, dateTime)) {
		    throw new DoctorAlreadyBookedException("Doctor already booked at this time");
		}

		if (appointmentRepository.existsByPatientAndAppointmentDateTime(patient, dateTime)) {
		    throw new PatientAlreadyBookedException("Patient already booked at this time");
		}
		 appointment.setDoctor(doctor);
		 appointment.setPatient(patient);
		 appointment.setAppointmentDateAndTime(dateTime);
		 appointment.setStatus(AppointmentStatus.BOOKED);
		 ResponseStructure<Appointment> response=new ResponseStructure<Appointment>();
		 response.setStatusCode(HttpStatus.CREATED.value());
		 response.setMessage("Appointment Booked successfull");
		 response.setData(appointmentDao.BookAppointment(appointment));
		 return new ResponseEntity<ResponseStructure<Appointment>>(response,HttpStatus.CREATED);
	}
	
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchAllAppointment(){
		ResponseStructure<List<Appointment>> response=new ResponseStructure<List<Appointment>>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("found all appointment");
		response.setData(appointmentDao.fetchAllAppointments());
		return new ResponseEntity<ResponseStructure<List<Appointment>>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<Appointment>> fetchAppointmentById(Long id){
		ResponseStructure<Appointment> response=new ResponseStructure<Appointment>();
		Optional<Appointment> opt=appointmentDao.fetchAppointmentById(id);
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Found Appointment By Id");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Appointment>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Id Does not Exist in DB");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchAppointmentByDate(LocalDate date){
		ResponseStructure<List<Appointment>> response= new ResponseStructure<List<Appointment>>();
		List<Appointment> appointment=appointmentDao.fetchAppointmentByDate(date);
		if(appointment.isEmpty()) {
			throw new IdNotFoundException("No Appointment Found On "+date);
		}
		else {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Found Appointment By Date");
			response.setData(appointment);
			return new ResponseEntity<ResponseStructure<List<Appointment>>>(response,HttpStatus.OK);
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchAppointmentByDoctorId(Long doctorId){
		ResponseStructure<List<Appointment>> response= new ResponseStructure<List<Appointment>>();
		List<Appointment> appointment=appointmentDao.fetchAppointmentByDoctorId(doctorId);
		if(appointment.isEmpty()) {
			throw new IdNotFoundException("No Appointment Found On "+doctorId);
		}
		else {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Found Appointment By doctorId");
			response.setData(appointment);
			return new ResponseEntity<ResponseStructure<List<Appointment>>>(response,HttpStatus.OK);
		}
	}

	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchAppointmentByPatientId(Long patientId){
		ResponseStructure<List<Appointment>> response= new ResponseStructure<List<Appointment>>();
		List<Appointment> appointment=appointmentDao.fetchAppointmentByPatientId(patientId);
		if(appointment.isEmpty()) {
			throw new IdNotFoundException("No Appointment Found On "+patientId);
		}
		else {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Found Appointment By patientId");
			response.setData(appointment);
			return new ResponseEntity<ResponseStructure<List<Appointment>>>(response,HttpStatus.OK);
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> fetchAppointmentByStatus(AppointmentStatus status){
		ResponseStructure<List<Appointment>> response= new ResponseStructure<List<Appointment>>();
		List<Appointment> appointment=appointmentDao.fetchAppointmentByStatus(status);
		if(appointment.isEmpty()) {
			throw new IdNotFoundException("No Appointment Found On "+status);
		}
		else {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Found Appointment By status");
			response.setData(appointment);
			return new ResponseEntity<ResponseStructure<List<Appointment>>>(response,HttpStatus.OK);
		}
	}
	
	public ResponseEntity<ResponseStructure<Appointment>> cancelAppointment(Long id){
		ResponseStructure<Appointment> response=new ResponseStructure<Appointment>();
		Optional<Appointment> opt=appointmentDao.fetchAppointmentById(id);	
		if(opt.isPresent()) {
			Appointment existingAppointment=opt.get();
			if(existingAppointment.getStatus()==AppointmentStatus.COMPLETED) {
				 throw new StatusCompletedException("Completed Appointment Cannot Be Cancelled");
			}
			existingAppointment.setStatus(AppointmentStatus.CANCELLED);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Appointmeent cancel succesfully");
			response.setData(appointmentDao.cancelAppointment(existingAppointment));
			return new ResponseEntity<ResponseStructure<Appointment>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Id Does not Exist in DB");
		}
	}
	
	public ResponseEntity<ResponseStructure<Appointment>> updateAppointmentStatus(Appointment appointment){
		ResponseStructure<Appointment> response=new ResponseStructure<Appointment>();
		if(appointment.getAppointmentId()==null) {
			response.setStatusCode(HttpStatus.BAD_REQUEST.value());
			response.setMessage("Id must be provided");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<Appointment>>(response,HttpStatus.BAD_REQUEST);
		}
		Optional<Appointment> opt=appointmentDao.fetchAppointmentById(appointment.getAppointmentId());
		if(opt.isPresent()) {
			Appointment existingAppointment=opt.get();
			existingAppointment.setStatus(appointment.getStatus());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Appointment Status Update Successfully");
			response.setData(appointmentDao.updateAppointmentStatus(existingAppointment));
			return new ResponseEntity<ResponseStructure<Appointment>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Id Does not Exist in DB");
		}
	}
	
	
}
