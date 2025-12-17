package com.app.payrollApp.client.model;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record ContractDTO(
        Integer employeeId,
        String contractType,
        String startDate,
        String endDate

) {
}
