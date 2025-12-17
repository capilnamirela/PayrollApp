package com.app.payrollApp.service;

import com.app.payrollApp.exceptions.ResourceNotFoundException;
import com.app.payrollApp.model.Employee;
import com.app.payrollApp.model.Employment;
import com.app.payrollApp.repository.EmployeeRepository;
import com.app.payrollApp.repository.EmploymentRepository;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.List;
@Data
@Service
public class EmploymentService {

    private EmployeeRepository employeeRepository;
    private final EmploymentRepository employmentRepository;

    public EmploymentService(EmploymentRepository employmentRepository) {
        this.employmentRepository = employmentRepository;
    }

    public List<Employment> getEmployment() {
        return employmentRepository.findAll();
    }

    public Employment getEmploymentById(Integer employeeId) {
        Employment employment = employmentRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Personal data for employee: %s were not found".formatted(employeeId)));
        return employment;
    }

    public Employment addNewEmployment(Employment newEmployee) {
       Employment newEmployeeData = Employment.builder()
                .employeeId(newEmployee.getEmployeeId())
                .hireDate(newEmployee.getHireDate())
                .department(newEmployee.getDepartment())
                .jobTitle(newEmployee.getJobTitle())
                .build();
        return employmentRepository.save(newEmployeeData);
    }

    public Employment updateEmployment(Integer employeeId, Employment updateEmployment) {
        Employment foundEmployee = getEmploymentById(employeeId);
        Employment updatedEmployment = Employment.builder()
                .employeeId(foundEmployee.getEmployeeId())
                .hireDate(updateEmployment.getHireDate())
                .department(updateEmployment.getDepartment())
                .jobTitle(updateEmployment.getJobTitle())
                .build();
        return employmentRepository.save(updatedEmployment);
    }

    public Employment deleteEmployment(Integer employeeId) {
        Employment employmentToDelete = employmentRepository.findByEmployeeId(employeeId);
        employmentRepository.deleteById(employeeId);
        return employmentToDelete;
    }
}


