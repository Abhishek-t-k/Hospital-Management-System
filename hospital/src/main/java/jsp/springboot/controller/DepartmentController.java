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
import jsp.springboot.entity.Department;
import jsp.springboot.service.DepartmentService;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {
	@Autowired
	private DepartmentService departmentService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Department>> createDepartment(@RequestBody Department department){
		return departmentService.createDepartment(department);
	}

	@GetMapping
	public ResponseEntity<ResponseStructure<List<Department>>> fetchAllDepartment(){
		return departmentService.fetchAllDepartment();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Department>> fetchDepartmentById(@PathVariable  Long id){
		return departmentService.fetchDepartmentById(id);
	}
	
	@PutMapping("/update")
	public ResponseEntity<ResponseStructure<Department>> updateDepartment(@RequestBody Department department){
		return departmentService.updateDepartment(department);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteDepartment(@PathVariable Long id){
		return departmentService.deleteDepartment(id);
	}
	
	@GetMapping("/by-name/{name}")
	public ResponseEntity<ResponseStructure<Department>> getByName(@PathVariable String name){
		return departmentService.getByDepartmentName(name);
	}
}
