package com.app.payrollApp.client.mapper;

import com.app.payrollApp.client.model.SalaryDTO;
import com.app.payrollApp.model.Salary;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Component
public class SalaryMapper {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    public static SalaryDTO toDtoSalary(Salary entity) {
        return SalaryDTO.builder()
                .employeeId(entity.getEmployeeId())
                .baseSalary(entity.getBaseSalary())
                .otherBenefits(entity.getOtherBenefits())
                .mealVouchers(entity.getMealVouchers())
                .validFrom(entity.getValidFrom().toString())
                .validTo(entity.getValidTo().toString())
                .build();
    }

    public static SalaryDTO toDtoUpdateSalary(Integer employeeId, Salary entity) {
        return SalaryDTO.builder()
                .baseSalary(entity.getBaseSalary())
                .otherBenefits(entity.getOtherBenefits())
                .mealVouchers(entity.getMealVouchers())
                .validFrom(entity.getValidFrom().toString())
                .validTo(entity.getValidTo().toString())
                .build();
    }

    public static Salary toEntitySalary(SalaryDTO salaryDTO) {
        return Salary.builder()
                .employeeId(salaryDTO.employeeId())
                .baseSalary(salaryDTO.baseSalary())
                .otherBenefits(salaryDTO.otherBenefits())
                .mealVouchers(salaryDTO.mealVouchers())
                .validFrom(LocalDate.parse(salaryDTO.validFrom(), formatter))
                .validTo(LocalDate.parse(salaryDTO.validTo(), formatter))
                .build();
    }
}
