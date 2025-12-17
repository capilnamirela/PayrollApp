package com.app.payrollApp.controller;

import com.app.payrollApp.service.PayslipCalculationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("payrollApp/salary")
public class PayslipController {

        private final PayslipCalculationService service;

        @GetMapping("/payslips")
        public List<Map<String, String>> getPayslips() {
            return service.getPayslips();
        }

        @GetMapping("/payslips/{employeeId}")
        public Map<String, String> payslipEmployeeId(@PathVariable Integer employeeId) {
            return service.payslipId(employeeId);
        }
    }

