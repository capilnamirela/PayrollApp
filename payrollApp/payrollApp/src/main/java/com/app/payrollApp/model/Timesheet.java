package com.app.payrollApp.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Builder
@With
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "timesheet")
public class Timesheet {
    @Id
    private Integer employeeId;
    @Column
    private Integer totalWorkingDays;
    @Column
    private Integer daysWorked;
    @Column
    private Integer daysLeavePaid;
    @Column
    private Integer daysLeaveUnpaid;

}
