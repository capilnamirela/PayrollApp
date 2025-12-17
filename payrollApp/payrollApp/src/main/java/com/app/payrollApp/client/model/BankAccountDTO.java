package com.app.payrollApp.client.model;

import lombok.Builder;

@Builder
public record BankAccountDTO(
        Integer employeeId,
        String iban,
        String bankName

) {}
