package com.example.demo.DTO;

import java.time.LocalDate;

import com.example.demo.Annotations.PasswordValidation;
import com.example.demo.Annotations.PrimeNumberValidation;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;


public class DepartmentDTO {
	
		private Long deptId;
		
		@NotBlank(message = "Name of the department cannot be blank")
	    @Size(min=2, max=10, message="Name of the department should have 2-10 characters")
		private String title;
		
		@AssertTrue
		private Boolean active;
		
		@PastOrPresent
		private LocalDate createdAt;
		
		@PasswordValidation
		private String departmentPassword;
		
		@PrimeNumberValidation
		private int numberOfStudent;
		
		@Future
		private LocalDate endDate;
		
		@Email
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
		
		
		public DepartmentDTO() {
			
		}
		
		public DepartmentDTO(Long deptId, String title, Boolean active, LocalDate createdAt, String departmentPassword,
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
