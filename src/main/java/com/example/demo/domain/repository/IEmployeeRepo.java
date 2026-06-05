package com.example.demo.domain.repository;

import com.example.demo.domain.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IEmployeeRepo extends JpaRepository<Employee, Long> {
}
