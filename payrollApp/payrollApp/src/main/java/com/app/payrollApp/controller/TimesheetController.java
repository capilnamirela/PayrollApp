package com.app.payrollApp.controller;

import com.app.payrollApp.client.mapper.TimesheetMapper;
import com.app.payrollApp.client.model.TimesheetDTO;
import com.app.payrollApp.model.Timesheet;
import com.app.payrollApp.repository.EmployeeRepository;
import com.app.payrollApp.repository.TimesheetRepository;
import com.app.payrollApp.service.TimesheetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import static com.app.payrollApp.client.mapper.TimesheetMapper.*;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("payrollApp")
public class TimesheetController {

        private final TimesheetService service;
        private final EmployeeRepository employeeRepository;
        private final TimesheetRepository timesheetRepository;

        @GetMapping("/timesheet")
        public List<TimesheetDTO> getTimesheet() {
            return service.getTimesheet().stream()
                    .map(TimesheetMapper::toDtoTimesheet)
                    .toList();
        }

        @GetMapping("/timesheet/{employeeId}")
        public TimesheetDTO getTimesheetById(@PathVariable Integer employeeId) {
            return toDtoTimesheet(service.getTimesheetByEmployeeId(employeeId));
        }

        @GetMapping("/timesheet/available-employeeIds")
        public ResponseEntity<List<Integer>> geAvailableEmployeeIds() {
            List<Integer> allEmployees = employeeRepository.findAllEmployeeIds();
            List<Integer> usedEmployees = timesheetRepository.findAllEmployeeIds();

        allEmployees.removeAll(usedEmployees);
        return ResponseEntity.ok(allEmployees);
        }

        @PostMapping("/timesheet")
        public TimesheetDTO addNewTimesheet(@RequestBody TimesheetDTO timesheetDTO) {
            Timesheet timesheetEntity = service.addTimesheet(toEntityTimesheet(timesheetDTO));
            return toDtoTimesheet(timesheetEntity);

        }

        @PutMapping("/timesheet/{employeeId}")
        public TimesheetDTO updateTimesheet(@PathVariable Integer employeeId, @RequestBody TimesheetDTO timesheetDTO) {
            return toDtoUpdateTimesheet(employeeId, service.updateTimesheet(employeeId, toEntityTimesheet(timesheetDTO)));

        }

        @DeleteMapping("/timesheet/{employeeId}")
        public TimesheetDTO deleteTimesheet(@PathVariable Integer employeeId) {
            return toDtoTimesheet(service.deleteTimesheet(employeeId));
        }
}
