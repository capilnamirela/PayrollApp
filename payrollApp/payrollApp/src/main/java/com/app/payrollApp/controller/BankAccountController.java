package com.app.payrollApp.controller;
import com.app.payrollApp.client.mapper.BankAccountMapper;
import com.app.payrollApp.client.model.BankAccountDTO;
import com.app.payrollApp.model.BankAccount;
import com.app.payrollApp.repository.BankAccountRepository;
import com.app.payrollApp.repository.EmployeeRepository;
import com.app.payrollApp.service.BankAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import static com.app.payrollApp.client.mapper.BankAccountMapper.*;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("payrollApp")
public class BankAccountController {

        private final BankAccountService service;
        private final EmployeeRepository employeeRepository;
        private final BankAccountRepository bankAccountRepository;

        @GetMapping("/bankAccount")
        public List<BankAccountDTO> getBankAccount() {
            return service.getBankAccount().stream()
                    .map(BankAccountMapper::toDtoBankAccount)
                    .toList();
        }

        @GetMapping("/bankAccount/{employeeId}")
        public BankAccountDTO getBankAccountById(@PathVariable Integer employeeId) {
            return toDtoBankAccount(service.getBankAccountById(employeeId));
        }

        @GetMapping("/bankAccount/available-employeeIds")
        public ResponseEntity<List<Integer>> geAvailableEmployeeIds() {
            List<Integer> allEmployees = employeeRepository.findAllEmployeeIds();
            List<Integer> usedEmployees = bankAccountRepository.findAllEmployeeIds();

            allEmployees.removeAll(usedEmployees);
            return ResponseEntity.ok(allEmployees);
        }

        @PostMapping("/bankAccount")
        public BankAccountDTO addNewBankAccount(@RequestBody BankAccountDTO bankAccountDTO) {
            BankAccount bankAccountEntity = service.addBankAccount(toEntityBankAccount(bankAccountDTO));
            return toDtoBankAccount(bankAccountEntity);

        }

        @PutMapping("/bankAccount/{employeeId}")
        public BankAccountDTO updateBankAccount(@PathVariable Integer employeeId, @RequestBody BankAccountDTO bankAccountDTO) {
            return toDtoUpdateBankAccount(employeeId, service.updateBankAccount(employeeId, toEntityBankAccount(bankAccountDTO)));
        }

            @DeleteMapping("/bankAccount/{employeeId}")
        public BankAccountDTO deleteBankAccount(@PathVariable Integer employeeId) {
            return toDtoBankAccount(service.deleteBankAccount(employeeId));
        }
}
