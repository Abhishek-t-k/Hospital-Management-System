package jsp.springboot.service;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jsp.springboot.dao.DepartmentDao;
import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Department;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.repository.DepartmentRepository;

@Service
public class DepartmentService {
	@Autowired
	private DepartmentDao departmentDao;
	
	public ResponseEntity<ResponseStructure<Department>> createDepartment(Department department){
		ResponseStructure<Department> response=new ResponseStructure<Department>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Department record save successfull");
		response.setData(departmentDao.createDepartment(department));
		return new ResponseEntity<ResponseStructure<Department>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Department>>> fetchAllDepartment(){
		ResponseStructure<List<Department>> response=new ResponseStructure<List<Department>>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Found All Department Record");
		response.setData(departmentDao.fetchAllDepartmennt());
		return new ResponseEntity<ResponseStructure<List<Department>>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<Department>> fetchDepartmentById(Long id){
		ResponseStructure<Department> response= new ResponseStructure<Department>();
		Optional<Department> opt=departmentDao.fetchDepartmentById(id);
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("found Department By Id");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Department>>(response,HttpStatus.CREATED);
		}
		else {
			throw new IdNotFoundException("Id Does not Exist in DB");
		}
	}
	
	public ResponseEntity<ResponseStructure<Department>> updateDepartment(Department department){
		ResponseStructure<Department> response=new ResponseStructure<Department>();
		if(department.getDepartmentId()==null) {
			response.setStatusCode(HttpStatus.BAD_REQUEST.value());
			response.setMessage("Id must be provided");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<Department>>(response,HttpStatus.BAD_REQUEST);
		}
		Optional<Department> opt=departmentDao.fetchDepartmentById(department.getDepartmentId());
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Department Record Updated");
			response.setData(departmentDao.updateDepartment(department));
			return new ResponseEntity<ResponseStructure<Department>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Id Does not Exist in DB");
		}
	}
	
	public ResponseEntity<ResponseStructure<String>> deleteDepartment(Long id) {
		ResponseStructure<String> response=new ResponseStructure<String>();
		Optional<Department> opt= departmentDao.fetchDepartmentById(id);
		if(opt.isPresent()) {
			departmentDao.deleteDepartment(opt.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Department Deleted Successfully");
			response.setData("Deleted");
			return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Id Does not Exist in DB");
		}
	}
	
	public ResponseEntity<ResponseStructure<Department>> getByDepartmentName(String name){
		 ResponseStructure<Department> response = new ResponseStructure<>();
	        response.setStatusCode(HttpStatus.OK.value());
	        response.setMessage("Department found");
	        response.setData(departmentDao.fetchByDepartmentName(name).orElseThrow(()->new RuntimeException("Department not found")));
	        return new ResponseEntity<ResponseStructure<Department>>(response,HttpStatus.OK);
	}
}

