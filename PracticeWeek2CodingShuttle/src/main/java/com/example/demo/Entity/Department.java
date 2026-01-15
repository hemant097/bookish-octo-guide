package com.example.demo.Entity;

import java.time.LocalDate;

import com.example.demo.Annotations.PasswordValidation;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="departments")// when we want to have table name different from entity class
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Department {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long deptId;
	
	private String title;
	private Boolean active;
	private LocalDate createdAt;
	private String departmentPassword;
	private int numberOfStudent;
	private LocalDate endDate;
	private String courseCoordinator;
	
	public String getDepartmentPassword() {
		return departmentPassword;
	}
	public void setDepartmentPassword(String departmentPassword) {
		this.departmentPassword = departmentPassword;
	}
	public int getNumberOfStudent() {
		return numberOfStudent;
	}
	public void setNumberOfStudent(int numberOfStudent) {
		this.numberOfStudent = numberOfStudent;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public String getCourseCoordinator() {
		return courseCoordinator;
	}
	public void setCourseCoordinator(String courseCoordinator) {
		this.courseCoordinator = courseCoordinator;
	}
	
	public Long getDeptId() {
		return deptId;
	}
	public void setDeptId(Long deptId) {
		this.deptId = deptId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public Boolean getActive() {
		return active;
	}
	public void setActive(Boolean active) {
		this.active = active;
	}
	
	public LocalDate getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}
	
	
	public Department() {
		
	}
	
	public Department(Long deptId, String title, Boolean active, LocalDate createdAt, String departmentPassword,
			int numberOfStudent, LocalDate endDate, String courseCoordinator) {
		super();
		this.deptId = deptId;
		this.title = title;
		this.active = active;
		this.createdAt = createdAt;
		this.departmentPassword = departmentPassword;
		this.numberOfStudent = numberOfStudent;
		this.endDate = endDate;
		this.courseCoordinator = courseCoordinator;
	}

}
