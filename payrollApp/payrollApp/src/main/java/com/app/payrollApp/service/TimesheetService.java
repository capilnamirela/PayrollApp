package com.app.payrollApp.service;

import com.app.payrollApp.exceptions.ResourceNotFoundException;
import com.app.payrollApp.model.Timesheet;
import com.app.payrollApp.repository.EmployeeRepository;
import com.app.payrollApp.repository.TimesheetRepository;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.List;
@Data
@Service
public class TimesheetService {

    private EmployeeRepository employeeRepository;
    private final TimesheetRepository timesheetRepository;

    public TimesheetService(TimesheetRepository timesheetRepository) {
        this.timesheetRepository = timesheetRepository;
    }

    public List<Timesheet> getTimesheet() {
        return timesheetRepository.findAll();
    }


    public Timesheet getTimesheetByEmployeeId(Integer employeeId) {
        Timesheet timesheetEmployee = timesheetRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Timesheet for employee with id: %s not found".formatted(employeeId)));
        return timesheetEmployee;
    }

    public Timesheet addTimesheet(Timesheet timesheetEmployee) {
        Timesheet addedTimesheet = Timesheet.builder()
                .employeeId(timesheetEmployee.getEmployeeId())
                .totalWorkingDays(timesheetEmployee.getTotalWorkingDays())
                .daysWorked(timesheetEmployee.getDaysWorked())
                .daysLeavePaid(timesheetEmployee.getDaysLeavePaid())
                .daysLeaveUnpaid(timesheetEmployee.getDaysLeaveUnpaid())
                .build();
        return timesheetRepository.save(addedTimesheet);

    }

    public Timesheet updateTimesheet(Integer employeeId, Timesheet updateTimesheet) {
        Timesheet foundEmployee = getTimesheetByEmployeeId(employeeId);
        Timesheet updatedTimesheet = Timesheet.builder()
                .employeeId(foundEmployee.getEmployeeId())
                .totalWorkingDays(updateTimesheet.getTotalWorkingDays())
                .daysWorked(updateTimesheet.getDaysWorked())
                .daysLeavePaid(updateTimesheet.getDaysLeavePaid())
                .daysLeaveUnpaid(updateTimesheet.getDaysLeaveUnpaid())
                .build();
        return timesheetRepository.save(updatedTimesheet);
    }
    public Timesheet deleteTimesheet(Integer employeeId) {
        Timesheet timesheetToDelete = timesheetRepository.findByEmployeeId(employeeId);
        timesheetRepository.deleteById(employeeId);
        return timesheetToDelete;
    }
}
