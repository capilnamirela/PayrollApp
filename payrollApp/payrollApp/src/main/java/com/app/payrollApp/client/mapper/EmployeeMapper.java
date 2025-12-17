package com.app.payrollApp.client.mapper;

import com.app.payrollApp.client.model.EmployeeDTO;
import com.app.payrollApp.model.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {
   public static EmployeeDTO toDtoEmployee(Employee entity) {
        return EmployeeDTO.builder()
                .employeeId(entity.getEmployeeId())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .nationalId(entity.getNationalId())
                .address(entity.getAddress())
                .minorChildren(entity.getMinorChildren())
                .build();
   }

    public static EmployeeDTO toDtoUpdateEmployee(Integer employeeId, Employee entity) {
        return EmployeeDTO.builder()
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .nationalId(entity.getNationalId())
                .address(entity.getAddress())
                .minorChildren(entity.getMinorChildren())
                .build();
    }

    public static Employee toEntityEmployee(EmployeeDTO employeeDTO) {
        return Employee.builder()
                .employeeId(employeeDTO.employeeId())
                .firstName(employeeDTO.firstName())
                .lastName(employeeDTO.lastName())
                .nationalId(employeeDTO.nationalId())
                .address(employeeDTO.address())
                .minorChildren(employeeDTO.minorChildren())
                .build();
    }
}
