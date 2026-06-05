package com.example.demo.controller;

import com.example.demo.domain.entity.Employee;
import com.example.demo.dto.EmployeeDto;
import com.example.demo.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public ResponseEntity<String> saveEmployee(@RequestBody EmployeeDto employeeDto){
        employeeService.saveEmployee(employeeDto);
        return ResponseEntity.ok().body("Employee saved successfully");
    }

    @PutMapping({"/{id}"})
    public ResponseEntity<String> putEmployee(@PathVariable Long id, @RequestBody EmployeeDto employeeDto){
        employeeService.putEmployee(id, employeeDto);
        return ResponseEntity.ok().body("Employee updated successfully");
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployee(){
        return ResponseEntity.ok().body(employeeService.getEmployees());
    }

    @GetMapping({"/{id}"})
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        return ResponseEntity.ok().body(employeeService.getEmployeeById(id));
    }

    @DeleteMapping({"/{id}"})
    public ResponseEntity<String> deleteEmployeeById(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok().body("Employee deleted successfully");
    }
}
