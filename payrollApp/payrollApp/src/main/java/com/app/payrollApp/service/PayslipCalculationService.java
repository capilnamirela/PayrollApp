package com.app.payrollApp.service;

import com.app.payrollApp.model.Salary;
import com.app.payrollApp.repository.EmployeeRepository;
import com.app.payrollApp.repository.SalaryRepository;
import com.app.payrollApp.repository.TimesheetRepository;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static java.lang.String.valueOf;

@Service
@Data
public class PayslipCalculationService {


    public static final double CAS_RATE = 0.25;
    public static final double CASS_RATE = 0.10;
    public static final double TAX_RATE = 0.10;
    private SalaryRepository salaryRepository;
    private TimesheetRepository timesheetRepository;
    private EmployeeRepository employeeRepository;

    public PayslipCalculationService(EmployeeRepository employeeRepository,
                                 SalaryRepository salaryRepository,
                                 TimesheetRepository timesheetRepository) {
        this.employeeRepository = employeeRepository;
        this.salaryRepository = salaryRepository;
        this.timesheetRepository = timesheetRepository;
    }


    public Map<String, String> payslipId(Integer employeeId) {
        Map<String, String> payslip = new HashMap<>();

        payslip.put("EmployeeId", valueOf(employeeRepository.findByEmployeeId(employeeId).getEmployeeId()));
        payslip.put("FirstNameLastName", employeeRepository.findByEmployeeId(employeeId).getLastName() + " " + employeeRepository.findByEmployeeId(employeeId).getFirstName());
        payslip.put("TotalWorkingDaysInMonth", valueOf(timesheetRepository.findByEmployeeId(employeeId).getTotalWorkingDays()));
        payslip.put("DaysWorked", valueOf(timesheetRepository.findByEmployeeId(employeeId).getDaysWorked()));
        payslip.put("DaysLeavePaid", valueOf(timesheetRepository.findByEmployeeId(employeeId).getDaysLeavePaid()));
        payslip.put("DaysLeaveUnpaid", valueOf(timesheetRepository.findByEmployeeId(employeeId).getDaysLeaveUnpaid()));
        payslip.put("AmountLeaveDays", valueOf(leaveAmount(employeeId)));
        payslip.put("AmountWorkedDays", valueOf(workedDaysAmount(employeeId)));
        payslip.put("OtherBenefits", valueOf(otherBenefits(employeeId)));
        payslip.put("MealVouchers", valueOf(mealVouchers(employeeId)));
        payslip.put("GrossIncome", valueOf(grossIncome(employeeId)));
        payslip.put("CAS", valueOf(amountCAS(employeeId)));
        payslip.put("CASS", valueOf(amountCASS(employeeId)));
        payslip.put("NoOfMinorChildren", valueOf(employeeRepository.findByEmployeeId(employeeId).getMinorChildren()));
        payslip.put("TaxDeduction", valueOf(taxDeduction(employeeId)));
        payslip.put("Tax", valueOf(taxAmount(employeeId)));
        payslip.put("NetIncome", valueOf(netIncome(employeeId)));
        return payslip;
    }

    public List<Map<String, String>> getPayslips() {
        List<Map<String, String>> payslips = new ArrayList<>();

        for (Salary salary : salaryRepository.findAll()) {
            if (salary != null && timesheetRepository.existsById(salary.getEmployeeId())) {
                Map<String, String> payslip = payslipId(salary.getEmployeeId());
                payslips.add(payslip);
            }
        }
        return payslips;
    }

    public String lastFirstName(Integer employeeId) {
        return employeeRepository.findByEmployeeId(employeeId).getLastName() + " " + employeeRepository.findByEmployeeId(employeeId).getFirstName();
    }

    public Integer leaveAmount(Integer employeeId) {
        Integer baseSalary = salaryRepository.findByEmployeeId(employeeId).getBaseSalary();
        Integer otherBenefits = salaryRepository.findByEmployeeId(employeeId).getOtherBenefits();
        Integer workingDays = timesheetRepository.findByEmployeeId(employeeId).getTotalWorkingDays();
        Integer leaveDays = timesheetRepository.findByEmployeeId(employeeId).getDaysLeavePaid();
        return (baseSalary + otherBenefits) * leaveDays /workingDays;
    }

    public Integer workedDaysAmount(Integer employeeId) {
        Integer baseSalary = salaryRepository.findByEmployeeId(employeeId).getBaseSalary();
        Integer workingDays = timesheetRepository.findByEmployeeId(employeeId).getTotalWorkingDays();
        Integer workedDays = timesheetRepository.findByEmployeeId(employeeId).getDaysWorked();
        return (baseSalary * workedDays) / workingDays;
    }

    public Integer otherBenefits(Integer employeeId) {
        Integer otherBenefits = salaryRepository.findByEmployeeId(employeeId).getOtherBenefits();
        Integer workingDays = timesheetRepository.findByEmployeeId(employeeId).getTotalWorkingDays();
        Integer workedDays = timesheetRepository.findByEmployeeId(employeeId).getDaysWorked();
        return (otherBenefits * workedDays) / workingDays;
    }

    public Integer mealVouchers(Integer employeeId) {
        Integer workedDays = timesheetRepository.findByEmployeeId(employeeId).getDaysWorked();
        Integer dailyMealVouchers = salaryRepository.findByEmployeeId(employeeId).getMealVouchers();
        return (dailyMealVouchers * workedDays);
    }

    public Integer grossIncome(Integer employeeId) {
        return (leaveAmount(employeeId) + workedDaysAmount(employeeId) + otherBenefits(employeeId) + mealVouchers(employeeId));
    }

    private int socialHealthContributionBase(Integer employeeId) {
        return leaveAmount(employeeId) + workedDaysAmount(employeeId) + otherBenefits(employeeId);
    }

    public Integer amountCAS(Integer employeeId) {
        return (int) (socialHealthContributionBase(employeeId) * CAS_RATE);
    }

    public Integer amountCASS(Integer employeeId) {
        return (int) (socialHealthContributionBase(employeeId) * CASS_RATE);
    }

    public int taxDeduction(Integer employeeId) {
        Double taxStandardDeduction = 0.00;
        Integer childDeduction;

        if ((employeeRepository.findByEmployeeId(employeeId).getMinorChildren() == 0) && ((grossIncome(employeeId) - StandardDeductionService.MINIMUM_WAGE) < 2000)) {
            taxStandardDeduction = (StandardDeductionService.StandardDeduction(grossIncome(employeeId)) * StandardDeductionService.MINIMUM_WAGE) / 100;
        }
        if ((employeeRepository.findByEmployeeId(employeeId).getMinorChildren() == 1) && ((grossIncome(employeeId) - StandardDeductionService.MINIMUM_WAGE) < 2000)) {
            taxStandardDeduction = ((StandardDeductionService.StandardDeduction(grossIncome(employeeId)) + 5) * StandardDeductionService.MINIMUM_WAGE) / 100;
        }
        if ((employeeRepository.findByEmployeeId(employeeId).getMinorChildren() == 2) && ((grossIncome(employeeId) - StandardDeductionService.MINIMUM_WAGE) < 2000)) {
            taxStandardDeduction = ((StandardDeductionService.StandardDeduction(grossIncome(employeeId)) + 10) * StandardDeductionService.MINIMUM_WAGE) / 100;
        }
        if ((employeeRepository.findByEmployeeId(employeeId).getMinorChildren() == 3) && ((grossIncome(employeeId) - StandardDeductionService.MINIMUM_WAGE) < 2000)) {
            taxStandardDeduction = ((StandardDeductionService.StandardDeduction(grossIncome(employeeId)) + 15) * StandardDeductionService.MINIMUM_WAGE) / 100;
        }
        if ((employeeRepository.findByEmployeeId(employeeId).getMinorChildren() >= 4) && ((grossIncome(employeeId) - StandardDeductionService.MINIMUM_WAGE) < 2000)) {
            taxStandardDeduction = ((StandardDeductionService.StandardDeduction(grossIncome(employeeId)) + 25) * StandardDeductionService.MINIMUM_WAGE) / 100;
        }


        childDeduction = employeeRepository.findByEmployeeId(employeeId).getMinorChildren() * 100;

        return (int) Math.min((taxStandardDeduction + childDeduction), (grossIncome(employeeId) - amountCAS(employeeId) - amountCASS(employeeId)));
    }

    private int taxBase(Integer employeeId) {

      return    leaveAmount(employeeId) +
                workedDaysAmount(employeeId) +
                otherBenefits(employeeId) +
                mealVouchers(employeeId) -
                amountCAS(employeeId) -
                amountCASS(employeeId) -
                taxDeduction(employeeId);

    }

    public Integer taxAmount(Integer employeeId) {
        return (int) (taxBase(employeeId) * TAX_RATE);
    }

    public Integer netIncome(Integer employeeId) {
        return taxBase(employeeId) - taxAmount(employeeId) + taxDeduction(employeeId);
    }
}
