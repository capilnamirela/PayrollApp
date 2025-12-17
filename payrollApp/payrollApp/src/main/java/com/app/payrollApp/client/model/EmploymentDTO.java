package com.app.payrollApp.client.model;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record EmploymentDTO(
        Integer employeeId,
        String hireDate,
        String department,
        String jobTitle
) {
}
