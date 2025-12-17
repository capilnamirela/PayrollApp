package com.app.payrollApp.client.mapper;

import com.app.payrollApp.client.model.BankAccountDTO;
import com.app.payrollApp.model.BankAccount;
import com.app.payrollApp.model.Employee;
import lombok.Builder;
import org.springframework.stereotype.Component;

@Component
public class BankAccountMapper {

    public static BankAccountDTO toDtoBankAccount(BankAccount entity) {
        return BankAccountDTO.builder()
              .employeeId(entity.getEmployeeId())
              .iban(entity.getIban())
              .bankName(entity.getBankName())
              .build();
    }

    public static BankAccountDTO toDtoUpdateBankAccount(Integer employeeId, BankAccount entity) {
        return BankAccountDTO.builder()
                .iban(entity.getIban())
                .bankName(entity.getBankName())
                .build();
    }

    public static BankAccount toEntityBankAccount(BankAccountDTO bankAccountDTO) {
        return BankAccount.builder()
                .employeeId(bankAccountDTO.employeeId())
                .iban(bankAccountDTO.iban())
                .bankName(bankAccountDTO.bankName())
                .build();
    }
}
