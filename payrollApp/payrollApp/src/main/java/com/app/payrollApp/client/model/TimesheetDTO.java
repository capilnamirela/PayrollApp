package com.app.payrollApp.client.model;

import jakarta.persistence.Column;
import lombok.Builder;

@Builder
public record TimesheetDTO(
        Integer employeeId,
        Integer totalWorkingDays,
        Integer daysWorked,
        Integer daysLeavePaid,
        Integer daysLeaveUnpaid

) {
}
