package com.app.payrollApp.client.model;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record SalaryDTO(
        Integer employeeId,
        Integer baseSalary,
        Integer otherBenefits,
        Integer mealVouchers,
        String validFrom,
        String validTo
) {
}
