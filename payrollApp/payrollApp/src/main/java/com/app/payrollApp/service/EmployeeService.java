package com.app.payrollApp.service;

import com.app.payrollApp.exceptions.ResourceNotFoundException;
import com.app.payrollApp.model.Employee;
import com.app.payrollApp.repository.EmployeeRepository;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.List;
@Data
@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getEmployee() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Integer employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee with id: %s was not found".formatted(employeeId)));
        return employee;
    }

    public Employee addNewEmployee(Employee newEmployee) {
        return employeeRepository.save(newEmployee);
    }

    public Employee updateEmployee(Integer employeeId, Employee updateEmployee) {
        Employee foundEmployee = getEmployeeById(employeeId);
        Employee updatedEmployee = Employee.builder()
                .employeeId(foundEmployee.getEmployeeId())
                .firstName(updateEmployee.getFirstName())
                .lastName(updateEmployee.getLastName())
                .nationalId(updateEmployee.getNationalId())
                .address(updateEmployee.getAddress())
                .minorChildren(updateEmployee.getMinorChildren())
                .build();
        return employeeRepository.save(updatedEmployee);
    }

    public Employee deleteEmployee(Integer employeeId) {
        Employee employeeToDelete = employeeRepository.findByEmployeeId(employeeId);
        employeeRepository.deleteById(employeeId);
        return employeeToDelete;
    }
}


