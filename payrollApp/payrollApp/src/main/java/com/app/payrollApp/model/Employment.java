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
@Table(name = "employment")
public class Employment {
    @Id
    private Integer employeeId;
    @Column
    private LocalDate hireDate;
    @Column
    private String department;
    @Column
    private String jobTitle;


}