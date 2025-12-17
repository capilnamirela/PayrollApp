package com.app.payrollApp.service;

import com.app.payrollApp.client.model.BankAccountDTO;
import com.app.payrollApp.exceptions.ResourceNotFoundException;
import com.app.payrollApp.model.BankAccount;
import com.app.payrollApp.model.Contract;
import com.app.payrollApp.model.Employee;
import com.app.payrollApp.model.Timesheet;
import com.app.payrollApp.repository.BankAccountRepository;
import com.app.payrollApp.repository.EmployeeRepository;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.List;
@Data
@Service
public class BankAccountService {

    private EmployeeRepository employeeRepository;
    private final BankAccountRepository bankAccountRepository;

    public BankAccountService(BankAccountRepository bankAccountRepository) {
        this.bankAccountRepository = bankAccountRepository;
    }

    public List<BankAccount> getBankAccount() {
        return bankAccountRepository.findAll();
    }

    public BankAccount getBankAccountById(Integer employeeId) {
        BankAccount bankAccount = bankAccountRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Bank account for employee with id: %s not found".formatted(employeeId)));
        return bankAccount;
    }

    public BankAccount addBankAccount(BankAccount bankAccount) {
        BankAccount addedBankAccount = BankAccount.builder()
                .employeeId(bankAccount.getEmployeeId())
                .iban(bankAccount.getIban())
                .bankName(bankAccount.getBankName())
                .build();
        return bankAccountRepository.save(addedBankAccount);
    }

    public BankAccount updateBankAccount(Integer employeeId, BankAccount updateBankAccount) {
        BankAccount foundBankAccount = getBankAccountById(employeeId);
        BankAccount updatedBankAccount = BankAccount.builder()
                .employeeId(foundBankAccount.getEmployeeId())
                .iban(updateBankAccount.getIban())
                .bankName(updateBankAccount.getBankName())
                .build();
        return bankAccountRepository.save(updatedBankAccount);
    }
    public BankAccount deleteBankAccount(Integer employeeId) {
        BankAccount bankAccountToDelete = bankAccountRepository.findByEmployeeId(employeeId);
        bankAccountRepository.deleteById(employeeId);
        return bankAccountToDelete;
    }
}
