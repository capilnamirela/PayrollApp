package com.app.payrollApp.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Builder
@With
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "bank_accounts")
public class BankAccount {
    @Id
    private Integer employeeId;
    @Column
    private String iban;
    @Column
    private String bankName;

}
