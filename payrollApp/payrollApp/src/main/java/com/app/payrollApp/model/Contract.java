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
@Table(name = "contracts")
public class Contract {
    @Id
    private Integer employeeId;
    @Column
    private String contractType;
    @Column
    private LocalDate startDate;
    @Column
    private LocalDate endDate;
}
