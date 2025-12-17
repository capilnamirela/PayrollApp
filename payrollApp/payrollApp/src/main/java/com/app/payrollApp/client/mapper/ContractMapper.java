package com.app.payrollApp.client.mapper;

import com.app.payrollApp.client.model.ContractDTO;
import com.app.payrollApp.model.Contract;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Component
public class ContractMapper {


    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    public static ContractDTO toDtoContract(Contract entity) {
        return ContractDTO.builder()
              .employeeId(entity.getEmployeeId())
              .contractType(entity.getContractType())
              .startDate(entity.getStartDate().toString())
              .endDate(entity.getEndDate().toString())
              .build();
    }

    public static ContractDTO toDtoUpdateContract(Integer employeeId,Contract entity) {
        return ContractDTO.builder()
                .contractType(entity.getContractType())
                .startDate(entity.getStartDate().toString())
                .endDate(entity.getEndDate().toString())
                .build();
    }

    public static Contract toEntityContract(ContractDTO contractDTO) {
        return Contract.builder()
                .employeeId(contractDTO.employeeId())
                .contractType(contractDTO.contractType())
                .startDate(LocalDate.parse(contractDTO.startDate(), formatter))
                .endDate(LocalDate.parse(contractDTO.endDate(), formatter))
                .build();
    }
}

