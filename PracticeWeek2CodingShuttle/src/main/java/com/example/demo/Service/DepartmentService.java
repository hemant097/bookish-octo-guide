package com.example.demo.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.DepartmentDTO;
import com.example.demo.Entity.Department;
import com.example.demo.Entity.Product;
import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.Repo.DepartmentRepo;

@Service
public class DepartmentService {
	
	private final DepartmentRepo dRepo;
	 private final ModelMapper modelMapper;
	
	DepartmentService(DepartmentRepo dRepo,ModelMapper modelMapper){
		
		this.dRepo = dRepo;
		this.modelMapper = modelMapper;
	}
	
	public Optional<DepartmentDTO> findDepartment(Long departmentid) {
		Optional<Department> dept = dRepo.findById(departmentid);
		System.out.println("got optional response in service class find method");
		return dept.map(d1->modelMapper.map(d1, DepartmentDTO.class));
	}

	public DepartmentDTO createNewDepartment(DepartmentDTO inputDepartment) {
		
		System.out.println("inside create new dept method of service class");
		
		 Department toMapDepartment = modelMapper.map(inputDepartment, Department.class);
		 
		 System.out.println("mapped deptDTO to department");
			

	        //saving to DB
		 Department savedDepartment = dRepo.save(toMapDepartment);
		 System.out.println("save to repo");
		 
		 System.out.println(savedDepartment.getTitle());
	
	        //returning DepartmentDTO using modelMapper
	     return modelMapper.map(savedDepartment,DepartmentDTO.class);
	}

	public List<DepartmentDTO> getAllDepartments() {
		// TODO Auto-generated method stub
		List<Department> departmentList = dRepo.findAll();
		
		
		return departmentList.stream()
				.map(dept -> modelMapper.map(dept, DepartmentDTO.class))
				.collect(Collectors.toList());
	}
	
	public Boolean deleteADepartment(Long departmentId) {
		whetherDepartmentExists(departmentId);
		
		dRepo.deleteById(departmentId);
		return true;
		
	}
	
	public void whetherDepartmentExists(Long deptId){
	       boolean exists =  dRepo.existsById(deptId);

	       if(!exists)
	           throw new ResourceNotFoundException("this department does not exist with id "+deptId);

	    }

	    

}
