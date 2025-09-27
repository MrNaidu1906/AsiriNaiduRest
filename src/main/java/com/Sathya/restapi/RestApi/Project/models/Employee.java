package com.Sathya.restapi.RestApi.Project.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    @NotBlank(message = "Name must not be empty")
    private String name;

    @NotNull(message = "Salary is required")
	 @Positive(message = "Salary must be a positive number")
    private Double salary;

    @NotBlank(message = "Gender must not be blank")
    @Pattern(regexp = "Male|Female|Other", message = "Gender must be Male, Female, or Other")
    private String gender;
   
    @Size(min = 2, max = 50, message = "Department must be between 2 and 50 characters")
    @NotBlank(message = "Department must not be blank")
    private String department;

}
