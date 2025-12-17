package com.app.payrollApp;

import com.app.payrollApp.repository.*;
import com.app.payrollApp.service.FileReader;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CommandRunner implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;
    private final EmploymentRepository employmentRepository;
    private final SalaryRepository salaryRepository;
    private final ContractRepository contractRepository;
    private final BankAccountRepository bankAccountRepository;
    private final TimesheetRepository timesheetRepository;
    private final FileReader fileReader;

    @Override
    public void run(String... args) {
        this.employeeRepository.saveAll(fileReader.getEmployeeData());
        this.employmentRepository.saveAll(fileReader.getEmploymentData());
        this.salaryRepository.saveAll(fileReader.getSalaryData());
        this.contractRepository.saveAll(fileReader.getContractData());
        this.bankAccountRepository.saveAll(fileReader.getBankAccountData());
        this.timesheetRepository.saveAll(fileReader.getTimesheetData());
    }
}





