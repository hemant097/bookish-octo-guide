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
	
	

}
