package com.app.payrollApp.repository;

import com.app.payrollApp.model.Employment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmploymentRepository extends JpaRepository<Employment, Integer> {

    Employment findByEmployeeId(Integer employeeId);

    @Query("SELECT e.employeeId FROM Employment e")
    List<Integer> findAllEmployeeIds();

}
