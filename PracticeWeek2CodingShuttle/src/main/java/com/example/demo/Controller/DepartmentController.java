package com.example.demo.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.DTO.DepartmentDTO;
import com.example.demo.Entity.Department;
import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.Service.DepartmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(path="/department")
public class DepartmentController {
	
	private final DepartmentService departmentService;
	
	
	DepartmentController(DepartmentService departmentService){
		this.departmentService = departmentService;
	}
	
	@GetMapping(path="/{deptId}")
	public ResponseEntity<DepartmentDTO> getDepartment(@PathVariable Long deptId){
		Optional<DepartmentDTO> deptDTO = departmentService.findDepartment(deptId);
		
		System.out.println("got optional response in getmapping with path variable");
		
		return deptDTO
				.map(dDTO -> ResponseEntity.ok(dDTO))
				.orElseThrow(()-> new ResourceNotFoundException("department not found with id "+deptId));
	}
	
    @GetMapping(path = "/all")
    public ResponseEntity<List<DepartmentDTO>> getAllEmployees(){
        return ResponseEntity.ok(departmentService.getAllDepartments());

    }

    @PostMapping("/add")
    public ResponseEntity<DepartmentDTO> createNewEmployee(@RequestBody @Valid DepartmentDTO inputDepartment){
    	System.out.println("inside create new dept method of controller class");
		
    	DepartmentDTO departmentDTO = departmentService.createNewDepartment(inputDepartment);

        return ResponseEntity.status(HttpStatus.CREATED)
                .header("successful", "successfully created")
                .body(departmentDTO);

    }
    
    @DeleteMapping(path="/{deptId}")
    public ResponseEntity<Boolean> deleteADepartment(@PathVariable Long deptId){
    	
    	 boolean deleted =  departmentService.deleteADepartment(deptId);
    	 
    	 
    	return new ResponseEntity<>(deleted,HttpStatus.OK);
    }

}
