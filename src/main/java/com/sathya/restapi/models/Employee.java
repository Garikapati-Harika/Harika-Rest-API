package com.sathya.restapi.models;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;

import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table

public class Employee {
	
	 @Id
	    @GeneratedValue(strategy = GenerationType.AUTO)
	    private long id;

	    @NotBlank(message = "Name is required")   // cannot be null/empty/blank
	    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
	    private String name;

	    @NotNull(message = "Salary is required")
	    @Min(value = 1000, message = "Salary must be at least 1000")
	    private Double salary;

	    @NotBlank(message = "Gender is required")
	    @Pattern(regexp = "Male|Female|Other", message = "Gender must be Male, Female, or Other")
	    private String gender;

	    @NotBlank(message = "Department is required")
	    @Size(max = 30, message = "Department name cannot exceed 30 characters")
	    private String department;
	}

