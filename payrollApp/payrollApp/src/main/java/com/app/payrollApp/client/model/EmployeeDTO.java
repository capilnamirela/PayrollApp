package com.app.payrollApp.client.model;

import lombok.Builder;

@Builder
public record EmployeeDTO(
        Integer employeeId,
        String firstName,
        String lastName,
        String nationalId,
        String address,
        Integer minorChildren
) {
}
