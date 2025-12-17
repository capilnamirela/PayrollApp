package com.app.payrollApp.service;

import com.app.payrollApp.model.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static java.lang.Integer.valueOf;

@Component
public class FileReader implements DataProvider {
        @Value("${file.employee}")
        private String fileEmployeePath;

        @Value("${file.employment}")
        private String fileEmploymentPath;

        @Value("${file.contract}")
        private String fileContractPath;

        @Value("${file.salary}")
        private String fileSalaryPath;

        @Value("${file.bankAccount}")
        private String fileBankAccountPath;

        @Value("${file.timesheet}")
        private String fileTimesheetPath;

        @Override
        public List<Employee> getEmployeeData() {
            try {
                return Files.lines(Path.of(fileEmployeePath))
                        .map(this::lineToEmployee)
                        .toList();
            } catch (IOException exception) {
                System.out.println("Error reading from file");
                return List.of();
            }
        }

        @Override
        public List<Employment> getEmploymentData() {
            try {
                return Files.lines(Path.of(fileEmploymentPath))
                        .map(this::lineToEmployment)
                        .toList();
            } catch (IOException exception) {
                System.out.println("Error reading from file");
                return List.of();
            }
        }

        @Override
        public List<Salary> getSalaryData() {
            try {
                return Files.lines(Path.of(fileSalaryPath))
                        .map(this::lineToSalary)
                        .toList();
            } catch (IOException exception) {
                System.out.println("Error reading from file");
                return List.of();
            }
        }

         @Override
         public List<Contract> getContractData() {
            try {
                return Files.lines(Path.of(fileContractPath))
                    .map(this::lineToContract)
                    .toList();
                } catch (IOException exception) {
                System.out.println("Error reading from file");
                return List.of();
                }
         }

         @Override
         public List<BankAccount> getBankAccountData() {
            try {
                return Files.lines(Path.of(fileBankAccountPath))
                    .map(this::lineToBankAccount)
                    .toList();
                } catch (IOException exception) {
                System.out.println("Error reading from file");
                return List.of();
                 }
        }

        @Override
        public List<Timesheet> getTimesheetData() {
            try {
                return Files.lines(Path.of(fileTimesheetPath))
                        .map(this::lineToTimesheet)
                        .toList();
            } catch (IOException exception) {
                System.out.println("Error reading from file");
                return List.of();
            }
        }

        private Employee lineToEmployee(String line) {
            String[] employee = line.split("\\|");
            return Employee.builder()
                    .employeeId(valueOf(employee[0]))
                    .firstName(employee[1])
                    .lastName(employee[2])
                    .nationalId(employee[3])
                    .address(employee[4])
                    .minorChildren(valueOf(employee[5]))
                    .build();
        }

        private Employment lineToEmployment(String line) {
            String[] employment = line.split("\\|");
            return Employment.builder()
                    .employeeId(valueOf(employment[0]))
                    .hireDate(readingDates(employment[1]))
                    .department(employment[2])
                    .jobTitle(employment[3])
                    .build();
        }

        private static LocalDate readingDates(String data) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            return LocalDate.parse(data, formatter);
        }

        private Salary lineToSalary(String line) {
            String[] salary = line.split("\\|");
            return Salary.builder()
                    .employeeId(valueOf(salary[0]))
                    .baseSalary(valueOf(salary[1]))
                    .otherBenefits(valueOf(salary[2]))
                    .mealVouchers(valueOf(salary[3]))
                    .validFrom(readingDates(salary[4]))
                    .validTo(readingDates(salary[5]))
                    .build();
        }

        private Contract lineToContract(String line) {
        String[] contract = line.split("\\|");
        return Contract.builder()
                .employeeId(valueOf(contract[0]))
                .contractType(contract[1])
                .startDate(readingDates(contract[2]))
                .endDate(readingDates(contract[3]))
                .build();
        }

        private BankAccount lineToBankAccount(String line) {
        String[] bankAccount = line.split("\\|");
        return BankAccount.builder()
                .employeeId(valueOf(bankAccount[0]))
                .iban(bankAccount[1])
                .bankName(bankAccount[2])
                .build();
        }

        private Timesheet lineToTimesheet(String line) {
            String[] timesheet = line.split("\\|");
            int employeeId = Integer.parseInt(timesheet[0]);
            int totalWorkingDays = Integer.parseInt(timesheet[1]);
            int daysWorked = Integer.parseInt(timesheet[2]);
            int daysLeavePaid = Integer.parseInt(timesheet[3]);
            int daysLeaveUnpaid = Integer.parseInt(timesheet[4]);

            if (daysWorked + daysLeavePaid + daysLeaveUnpaid > totalWorkingDays) {
                throw new IllegalArgumentException(
                        "Invalid timesheet data for employee " + employeeId +
                                ": total of days worked + leave paid + leave unpaid " +
                                "exceeds total working days."
                );
            }
            return Timesheet.builder()
                    .employeeId(valueOf(timesheet[0]))
                    .totalWorkingDays(valueOf(timesheet[1]))
                    .daysWorked(valueOf(timesheet[2]))
                    .daysLeavePaid(valueOf(timesheet[3]))
                    .daysLeaveUnpaid(valueOf(timesheet[4]))
                    .build();
        }
}


