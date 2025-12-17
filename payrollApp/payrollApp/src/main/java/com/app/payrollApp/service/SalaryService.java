package com.app.payrollApp.service;

import com.app.payrollApp.exceptions.ResourceNotFoundException;
import com.app.payrollApp.model.Salary;
import com.app.payrollApp.repository.EmployeeRepository;
import com.app.payrollApp.repository.SalaryRepository;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.List;
@Data
@Service
public class SalaryService {

    private final SalaryRepository salaryRepository;
    private EmployeeRepository employeeRepository;

    public SalaryService(SalaryRepository salaryRepository) {
        this.salaryRepository = salaryRepository;
    }

    public List<Salary> getSalary() {
        return salaryRepository.findAll();
    }

    public Salary getSalaryById(Integer employeeId) {
        Salary salaryEmployeeId = salaryRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Salary for employee with id: %s not found".formatted(employeeId)));
        return salaryEmployeeId;
    }

    public Salary addNewEmployeeSalary(Salary newEmployee) {
        Salary salaryForNewEmployee = Salary.builder()
                .employeeId(newEmployee.getEmployeeId())
                .baseSalary(newEmployee.getBaseSalary())
                .otherBenefits(newEmployee.getOtherBenefits())
                .mealVouchers(newEmployee.getMealVouchers())
                .validFrom(newEmployee.getValidFrom())
                .validTo(newEmployee.getValidTo())
                .build();
        return salaryRepository.save(salaryForNewEmployee);
    }

    public Salary updateSalary(Integer employeeId, Salary updateSalary) {
        Salary foundEmployee = getSalaryById(employeeId);
        Salary updatedSalary = Salary.builder()
                .employeeId(foundEmployee.getEmployeeId())
                .baseSalary(updateSalary.getBaseSalary())
                .otherBenefits(updateSalary.getOtherBenefits())
                .mealVouchers(updateSalary.getMealVouchers())
                .validFrom(updateSalary.getValidFrom())
                .validTo(updateSalary.getValidFrom())
                .build();
        return salaryRepository.save(updatedSalary);
    }

    public Salary deleteSalary(Integer employeeId) {
        Salary salaryToDelete = salaryRepository.findByEmployeeId(employeeId);
        salaryRepository.deleteById(employeeId);
        return salaryToDelete;
    }
}
