package com.app.payrollApp.controller;

import com.app.payrollApp.client.mapper.ContractMapper;
import com.app.payrollApp.client.model.ContractDTO;
import com.app.payrollApp.model.Contract;
import com.app.payrollApp.repository.ContractRepository;
import com.app.payrollApp.repository.EmployeeRepository;
import com.app.payrollApp.service.ContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import static com.app.payrollApp.client.mapper.ContractMapper.*;
import static com.app.payrollApp.client.mapper.SalaryMapper.toDtoSalary;
import static com.app.payrollApp.client.mapper.SalaryMapper.toEntitySalary;
@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("payrollApp")
public class ContractController {

        private final ContractService service;
        private final EmployeeRepository employeeRepository;
        private final ContractRepository contractRepository;

        @GetMapping("/contract")
        public List<ContractDTO> getContract() {
            return service.getContract().stream()
                    .map(ContractMapper::toDtoContract)
                    .toList();
        }

        @GetMapping("/contract/{employeeId}")
        public ContractDTO getContractById(@PathVariable Integer employeeId) {
            return toDtoContract(service.getContractById(employeeId));
        }

        @GetMapping("/contract/available-employeeIds")
        public ResponseEntity<List<Integer>> geAvailableEmployeeIds(){
            List<Integer> allEmployees = employeeRepository.findAllEmployeeIds() ;
            List<Integer> usedEmployees = contractRepository.findAllEmployeeIds();

        allEmployees.removeAll(usedEmployees);
        return ResponseEntity.ok(allEmployees);
    }

        @PostMapping("/contract")
        public ContractDTO addNewContract(@RequestBody ContractDTO newContractDTO) {

            Contract contractEntity = service.addContract(toEntityContract(newContractDTO));
            return toDtoContract(contractEntity);

        }

        @PutMapping("/contract/{employeeId}")
        public ContractDTO updateContract(@PathVariable Integer employeeId,
                                          @RequestBody ContractDTO updateContractDTO){
           return toDtoUpdateContract(employeeId, service.updateContract(employeeId,toEntityContract(updateContractDTO)));
        }

        @DeleteMapping("/contract/{employeeId}")
        public ContractDTO deleteContract(@PathVariable Integer employeeId) {
            return toDtoContract(service.deleteContract(employeeId));
        }
}
