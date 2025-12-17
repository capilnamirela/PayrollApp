package com.app.payrollApp.controller;

import com.app.payrollApp.client.mapper.EmploymentMapper;
import com.app.payrollApp.client.model.EmploymentDTO;
import com.app.payrollApp.model.Employment;
import com.app.payrollApp.repository.EmployeeRepository;
import com.app.payrollApp.repository.EmploymentRepository;
import com.app.payrollApp.service.EmploymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.app.payrollApp.client.mapper.EmploymentMapper.*;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("payrollApp")
public class EmploymentController {

    private final EmploymentService service;
    private final EmployeeRepository employeeRepository;
    private final EmploymentRepository employmentRepository;

    @GetMapping("/employment")
    public List<EmploymentDTO> getEmployment() {
        return service.getEmployment().stream()
                .map(EmploymentMapper::toDto)
                .toList();
    }

    @GetMapping("/employment/{employeeId}")
    public EmploymentDTO getEmploymentById(@PathVariable Integer employeeId) {
        return toDto(service.getEmploymentById(employeeId));
    }

    @GetMapping("/employment/available-employeeIds")
    public ResponseEntity<List<Integer>> geAvailableEmployeeIds(){
        List<Integer> allEmployees = employeeRepository.findAllEmployeeIds() ;
        List<Integer> usedEmployees = employmentRepository.findAllEmployeeIds();

        allEmployees.removeAll(usedEmployees);
        return ResponseEntity.ok(allEmployees);
    }


    @PostMapping("/employment")
    public EmploymentDTO addNewEmployment(@RequestBody EmploymentDTO newEmployeeDTO) {
        Employment employmentEntity =
                service.addNewEmployment(toEntity(newEmployeeDTO));
        return toDto(employmentEntity);

    }

    @PutMapping("/employment/{employeeId}")
    public EmploymentDTO updateEmployment(@PathVariable Integer employeeId,
                                          @RequestBody EmploymentDTO updateEmploymentDTO) {

        return toDtoUpdate(employeeId, service.updateEmployment(employeeId, toEntity(updateEmploymentDTO)));
    }

    @DeleteMapping("/employment/{employeeId}")
    public EmploymentDTO deleteEmployment(@PathVariable Integer employeeId) {
        return toDto(service.deleteEmployment(employeeId));
    }
}




