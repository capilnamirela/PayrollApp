package com.app.payrollApp.service;

import com.app.payrollApp.exceptions.ResourceNotFoundException;
import com.app.payrollApp.model.Contract;
import com.app.payrollApp.repository.ContractRepository;
import com.app.payrollApp.repository.EmployeeRepository;
import lombok.Data;
import org.springframework.stereotype.Service;


import java.util.List;
@Data
@Service
public class ContractService {
    private EmployeeRepository employeeRepository;
    private final ContractRepository contractRepository;

    public ContractService(ContractRepository contractRepository) {
        this.contractRepository = contractRepository;
    }

    public List<Contract> getContract() {
        return contractRepository.findAll();
    }

    public Contract getContractById(Integer employeeId) {
        Contract contract = contractRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Contract for employee with id: %s not found".formatted(employeeId)));
        return contract;
    }

    public Contract addContract(Contract contractEmployee) {
        Contract addedContract = Contract.builder()
                .employeeId(contractEmployee.getEmployeeId())
                .contractType(contractEmployee.getContractType())
                .startDate(contractEmployee.getStartDate())
                .endDate(contractEmployee.getEndDate())
                .build();
        return contractRepository.save(addedContract);
    }

    public Contract updateContract(Integer employeeId, Contract updateContract) {
        Contract foundContract = getContractById(employeeId);
        Contract updatedContract = Contract.builder()
                .employeeId(foundContract.getEmployeeId())
                .contractType(updateContract.getContractType())
                .startDate(updateContract.getStartDate())
                .endDate(updateContract.getEndDate())
                .build();
        return contractRepository.save(updatedContract);
    }
    public Contract deleteContract(Integer employeeId) {
        Contract contractToDelete = contractRepository.findByEmployeeId(employeeId);
        contractRepository.deleteById(employeeId);
        return contractToDelete;
    }
}
