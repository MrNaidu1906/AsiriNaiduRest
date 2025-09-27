package com.Sathya.restapi.RestApi.Project.repository;


import com.Sathya.restapi.RestApi.Project.models.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
