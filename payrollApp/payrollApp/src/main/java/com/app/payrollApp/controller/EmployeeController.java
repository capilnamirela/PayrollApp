package com.app.payrollApp.controller;

import com.app.payrollApp.client.mapper.EmployeeMapper;
import com.app.payrollApp.client.model.EmployeeDTO;
import com.app.payrollApp.model.Employee;
import com.app.payrollApp.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.app.payrollApp.client.mapper.EmployeeMapper.*;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("payrollApp")
public class EmployeeController {

    private final EmployeeService service;

    @GetMapping("/employee")
    public List<EmployeeDTO> getEmployee() {
        return service.getEmployee().stream()
                .map(EmployeeMapper::toDtoEmployee)
                .toList();
    }

    @GetMapping("/employee/{employeeId}")
    public EmployeeDTO getEmployeeById(@PathVariable Integer employeeId) {
        return toDtoEmployee(service.getEmployeeById(employeeId));
    }

    @PostMapping("/employee")
    public EmployeeDTO addNewEmployee(@RequestBody EmployeeDTO newEmployeeDTO) {
        Employee employeeEntity = service.addNewEmployee(toEntityEmployee(newEmployeeDTO));
        return toDtoEmployee(employeeEntity);
    }

    @PutMapping("/employee/{employeeId}")
    public EmployeeDTO updateEmployee(@PathVariable Integer employeeId, @RequestBody EmployeeDTO employeeDTO) {
        return toDtoUpdateEmployee(employeeId, service.updateEmployee(employeeId, toEntityEmployee(employeeDTO)));
    }

    @DeleteMapping("/employee/{employeeId}")
    public EmployeeDTO deleteEmployee(@PathVariable Integer employeeId) {
        return toDtoEmployee(service.deleteEmployee(employeeId));
    }
}



