package com.app.payrollApp.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@Builder
@With
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "salaries")
public class Salary {
    @Id
    private Integer employeeId;
    @Column
    private Integer baseSalary;
    @Column
    private Integer otherBenefits;
    @Column
    private Integer mealVouchers;
    @Column
    private LocalDate validFrom;
    @Column
    private LocalDate validTo;

}
