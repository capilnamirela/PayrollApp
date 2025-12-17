package com.app.payrollApp.repository;

import com.app.payrollApp.model.Salary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SalaryRepository extends JpaRepository<Salary, Integer> {
     Salary findByEmployeeId(Integer employeeId);

     @Query("SELECT s.employeeId FROM Salary s")
     List<Integer> findAllEmployeeIds();
}
