package com.app.payrollApp.client.mapper;

import com.app.payrollApp.client.model.EmploymentDTO;
import com.app.payrollApp.model.Employment;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Component
public class EmploymentMapper {

       private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        public static EmploymentDTO toDto(Employment entity) {
           return EmploymentDTO.builder()
                   .employeeId(entity.getEmployeeId())
                   .hireDate(entity.getHireDate().toString())
                   .department(entity.getDepartment())
                   .jobTitle(entity.getJobTitle())
                   .build();
        }

        public static EmploymentDTO toDtoUpdate(Integer employeeId, Employment entity) {
            return EmploymentDTO.builder()
                    .hireDate(entity.getHireDate().toString())
                    .department(entity.getDepartment())
                    .jobTitle(entity.getJobTitle())
                    .build();
        }

        public static Employment toEntity(EmploymentDTO employmentDTO) {
            return Employment.builder()
                    .employeeId(employmentDTO.employeeId())
                    .hireDate(LocalDate.parse(employmentDTO.hireDate(),formatter))
                    .department(employmentDTO.department())
                    .jobTitle(employmentDTO.jobTitle())
                    .build();
        }
    }
