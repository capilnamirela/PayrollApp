package com.app.payrollApp.repository;

import com.app.payrollApp.model.Contract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContractRepository extends JpaRepository<Contract, Integer> {
      Contract findByEmployeeId(Integer employeeId);
      @Query("SELECT c.employeeId FROM Contract c")
      List<Integer> findAllEmployeeIds();
}
