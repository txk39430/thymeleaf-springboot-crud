package com.thymeleaf_springboot.crudwebapp.repository;

import com.thymeleaf_springboot.crudwebapp.model.Employee;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
