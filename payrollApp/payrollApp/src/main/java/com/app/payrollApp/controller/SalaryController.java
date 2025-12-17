package com.app.payrollApp.controller;

import com.app.payrollApp.client.mapper.SalaryMapper;
import com.app.payrollApp.client.model.SalaryDTO;
import com.app.payrollApp.model.Salary;
import com.app.payrollApp.repository.EmployeeRepository;
import com.app.payrollApp.repository.SalaryRepository;
import com.app.payrollApp.service.SalaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.app.payrollApp.client.mapper.SalaryMapper.*;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("payrollApp")
public class SalaryController {

        private final SalaryService service;
        private final EmployeeRepository employeeRepository;
        private final SalaryRepository salaryRepository;

        @GetMapping("/salary")
        public List<SalaryDTO> getSalary() {
            return service.getSalary().stream()
                    .map(SalaryMapper::toDtoSalary)
                    .toList();
        }

        @GetMapping("/salary/{employeeId}")
        public SalaryDTO getSalaryById(@PathVariable Integer employeeId) {
            return toDtoSalary(service.getSalaryById(employeeId));
        }

        @GetMapping("/salary/available-employeeIds")
        public ResponseEntity<List<Integer>> geAvailableEmployeeIds() {
            List<Integer> allEmployees = employeeRepository.findAllEmployeeIds();
            List<Integer> usedEmployees = salaryRepository.findAllEmployeeIds();

        allEmployees.removeAll(usedEmployees);
        return ResponseEntity.ok(allEmployees);
    }

        @PostMapping("/salary")
        public SalaryDTO addNewSalary(@RequestBody SalaryDTO newSalaryDTO) {

            Salary salaryEntity = service.addNewEmployeeSalary(toEntitySalary(newSalaryDTO));
            return toDtoSalary(salaryEntity);

        }

        @PutMapping("/salary/{employeeId}")
        public SalaryDTO updateSalary(@PathVariable Integer employeeId, @RequestBody SalaryDTO updateSalary) {
            return toDtoUpdateSalary(employeeId, service.updateSalary(employeeId, toEntitySalary(updateSalary)));

        }

        @DeleteMapping("/salary/{employeeId}")
        public SalaryDTO deleteSalary(@PathVariable Integer employeeId) {
            return toDtoSalary(service.deleteSalary(employeeId));
        }
    }
