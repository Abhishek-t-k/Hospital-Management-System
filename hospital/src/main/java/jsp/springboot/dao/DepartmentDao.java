package jsp.springboot.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.springboot.entity.Department;
import jsp.springboot.repository.DepartmentRepository;

@Repository
public class DepartmentDao {
	@Autowired
	private DepartmentRepository departmentRepository;
	
	public Department createDepartment(Department department) {
		return departmentRepository.save(department);
	}

	public List<Department> fetchAllDepartmennt(){
		return departmentRepository.findAll();
	}
	
	public Optional<Department> fetchDepartmentById(Long id){
		return departmentRepository.findById(id);
	}
	
	public Department updateDepartment(Department department) {
		return departmentRepository.save(department);
	}
	
	public void deleteDepartment(Department department) {
		departmentRepository.delete(department);
	}
	
	public Optional<Department> fetchByDepartmentName(String name){
		return departmentRepository.findByDepartmentName(name);
	}
	
}
