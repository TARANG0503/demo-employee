package com.example.demo.service;

import com.example.demo.domain.entity.Employee;
import com.example.demo.domain.repository.IEmployeeRepo;
import com.example.demo.dto.EmployeeDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final IEmployeeRepo employeeRepo;

    public EmployeeService(IEmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    public List<Employee> getEmployees(){
        return employeeRepo.findAll();
    }

    public Employee getEmployeeById(Long id){
        return employeeRepo.findById(id).orElse(null);
    }

    public void saveEmployee(EmployeeDto request){
        Employee employee = new Employee();
        employee.setName(request.getName());
        employeeRepo.save(employee);
    }

    public void deleteEmployee(Long id){
        employeeRepo.deleteById(id);
    }

    public void putEmployee(Long id, EmployeeDto request){
        Employee employee = employeeRepo.findById(id).orElse(null);
        if(employee != null){
            employee.setName(request.getName());
            employeeRepo.save(employee);
        }
    }
}
