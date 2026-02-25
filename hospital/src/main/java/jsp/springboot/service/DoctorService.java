package jsp.springboot.service;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jsp.springboot.dao.DoctorDao;
import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Department;
import jsp.springboot.entity.Doctor;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.repository.DepartmentRepository;

@Service
public class DoctorService {
	@Autowired
	private DoctorDao doctorDao;
	
	@Autowired
	private DepartmentRepository departmentRepository;
	
	public ResponseEntity<ResponseStructure<Doctor>> addDoctor(Doctor doctor){
		 Optional<Department> opt =departmentRepository.findById(doctor.getDepartment().getDepartmentId());
		 if(opt.isPresent()) {
			doctor.setDepartment(opt.get());
			ResponseStructure<Doctor> response=new ResponseStructure<Doctor>();
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("Doctor Record add Successfully");
			response.setData(doctorDao.addDoctor(doctor));
			return new ResponseEntity<ResponseStructure<Doctor>>(response,HttpStatus.CREATED);
		 }
		 else{
		    throw new IdNotFoundException("Department Id Does Not Exist in DB");
		    }
	}
	
	
	public ResponseEntity<ResponseStructure<List<Doctor>>> getAllDoctor(){
		ResponseStructure<List<Doctor>> response=new ResponseStructure<List<Doctor>>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Found All Doctor Record");
		response.setData(doctorDao.fetchAllDoctor());
		return new ResponseEntity<ResponseStructure<List<Doctor>>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<Doctor>> getDoctorById(Long id){
		ResponseStructure<Doctor> response=new ResponseStructure<Doctor>();
		Optional<Doctor> opt=doctorDao.fetchDoctorById(id);
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Found Doctor By Id");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Doctor>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Id Does not Exist in DB");
		}	
	}
	
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorBySpecialization(String spec){
		ResponseStructure<List<Doctor>> response=new ResponseStructure<List<Doctor>>();
		List<Doctor> doctor=doctorDao.fetchDoctorBySpecialization(spec);
		if(!doctor.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Found Doctor By Specialization");
			response.setData(doctor);
			return new ResponseEntity<ResponseStructure<List<Doctor>>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Specialization Does not Exist in DB");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorsByDepartmentId(Long departmentId){

	    List<Doctor> doctors = doctorDao.fetchDoctorsByDepartmentId(departmentId);

	    if(!doctors.isEmpty()){
	        ResponseStructure<List<Doctor>> response = new ResponseStructure<>();
	        response.setStatusCode(HttpStatus.OK.value());
	        response.setMessage("Doctors found in department");
	        response.setData(doctors);
	        return new ResponseEntity<>(response, HttpStatus.OK);
	    } else {
	        throw new IdNotFoundException("No doctors found in this department");
	    }
	}

	public ResponseEntity<ResponseStructure<List<Doctor>>> 
	getDoctorsByPatient(Long patientId){

	    List<Doctor> doctors = doctorDao.fetchDoctorsByPatientId(patientId);

	    if(!doctors.isEmpty()){
	        ResponseStructure<List<Doctor>> response = new ResponseStructure<>();
	        response.setStatusCode(HttpStatus.OK.value());
	        response.setMessage("Doctors found for patient");
	        response.setData(doctors);
	        return new ResponseEntity<>(response, HttpStatus.OK);
	    } else {
	        throw new IdNotFoundException("No doctors found for this patient");
	    }
	}

	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorByAppointmentId(Long appointmentId) {
		List<Doctor> doctors = doctorDao.fetchDoctorByAppointmentId(appointmentId);
		if (doctors.isEmpty()) {
			throw new IdNotFoundException("No doctor found for this appointment");
			}
		ResponseStructure<List<Doctor>> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Doctor fetched successfully");
		response.setData(doctors);
		return new ResponseEntity<>(response, HttpStatus.OK);
		}
	
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorByAvailableDays(String day){
		List<Doctor> doctors = doctorDao.fetchDoctorByAvailableDay(day);
		if(doctors.isEmpty()) {
			throw new IdNotFoundException("No doctors available on " + day);
		}
	    ResponseStructure<List<Doctor>> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Doctors available on " + day);
	    response.setData(doctors);
	    return new ResponseEntity<ResponseStructure<List<Doctor>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Doctor>> updateDoctorInFo(Doctor doctor){
		ResponseStructure<Doctor> response=new ResponseStructure<Doctor>();
		if(doctor.getDoctorId()==null) {
			response.setStatusCode(HttpStatus.BAD_REQUEST.value());
			response.setMessage("Id must be provided");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<Doctor>>(response,HttpStatus.BAD_REQUEST);
		}
		Optional<Doctor> opt=doctorDao.fetchDoctorById(doctor.getDoctorId());
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctor Record Updated");
			response.setData(doctorDao.updateDoctorInFo(doctor));
			return new ResponseEntity<ResponseStructure<Doctor>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Id Does not Exist in DB");
		}
	}

	public ResponseEntity<ResponseStructure<String>> deleteDoctor(Long id) {
		ResponseStructure<String> response=new ResponseStructure<String>();
		Optional<Doctor> opt= doctorDao.fetchDoctorById(id);
		if(opt.isPresent()) {
			doctorDao.deleteDoctor(opt.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctor Deleted Successfully");
			response.setData("Deleted");
			return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Id Does not Exist in DB");
		}
	}
	
}
