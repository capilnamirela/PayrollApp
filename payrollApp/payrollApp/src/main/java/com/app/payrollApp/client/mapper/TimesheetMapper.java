package com.app.payrollApp.client.mapper;


import com.app.payrollApp.client.model.TimesheetDTO;
import com.app.payrollApp.model.Timesheet;
import org.springframework.stereotype.Component;

@Component
public class TimesheetMapper {

    public static TimesheetDTO toDtoTimesheet(Timesheet entity) {
        return TimesheetDTO.builder()
                .employeeId(entity.getEmployeeId())
                .totalWorkingDays(entity.getTotalWorkingDays())
                .daysWorked(entity.getDaysWorked())
                .daysLeavePaid(entity.getDaysLeavePaid())
                .daysLeaveUnpaid(entity.getDaysLeaveUnpaid())
                .build();
    }

    public static TimesheetDTO toDtoUpdateTimesheet(Integer employeeId, Timesheet entity) {
        return TimesheetDTO.builder()
                .totalWorkingDays(entity.getTotalWorkingDays())
                .daysWorked(entity.getDaysWorked())
                .daysLeavePaid(entity.getDaysLeavePaid())
                .daysLeaveUnpaid(entity.getDaysLeaveUnpaid())
                .build();
    }

    public static Timesheet toEntityTimesheet(TimesheetDTO timesheetDTO) {
        return Timesheet.builder()
                .employeeId(timesheetDTO.employeeId())
                .totalWorkingDays(timesheetDTO.totalWorkingDays())
                .daysWorked(timesheetDTO.daysWorked())
                .daysLeavePaid(timesheetDTO.daysLeavePaid())
                .daysLeaveUnpaid(timesheetDTO.daysLeaveUnpaid())
                .build();
    }
}
