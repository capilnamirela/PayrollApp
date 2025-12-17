package com.app.payrollApp.repository;

import com.app.payrollApp.model.Timesheet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.sql.Time;
import java.util.List;

@Repository
public interface TimesheetRepository extends JpaRepository<Timesheet, Integer> {
   Timesheet findByEmployeeId(Integer employeeId);

   @Query("SELECT t.employeeId FROM Timesheet t")
   List<Integer> findAllEmployeeIds();
}
