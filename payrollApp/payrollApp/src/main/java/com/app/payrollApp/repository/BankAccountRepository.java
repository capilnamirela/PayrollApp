package com.app.payrollApp.repository;

import com.app.payrollApp.model.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BankAccountRepository extends JpaRepository<BankAccount, Integer> {
    BankAccount findByEmployeeId(Integer employeeId);

    @Query("SELECT b.employeeId FROM BankAccount b")
    List<Integer> findAllEmployeeIds();

}
