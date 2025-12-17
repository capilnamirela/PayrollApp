package com.app.payrollApp.repository;

import com.app.payrollApp.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    Employee findByEmployeeId(Integer employeeId);

    @Query("SELECT e.employeeId FROM Employee e")
    List<Integer> findAllEmployeeIds();
}
