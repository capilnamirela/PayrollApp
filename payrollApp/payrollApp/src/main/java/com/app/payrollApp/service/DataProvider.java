package com.app.payrollApp.service;

import java.io.IOException;
import java.util.List;

public interface DataProvider {

    List<?> getEmployeeData() throws IOException;

    List<?> getEmploymentData() throws IOException;

    List<?> getSalaryData() throws IOException;

    List<?> getContractData() throws IOException;

    List<?> getBankAccountData() throws IOException;

    List<?> getTimesheetData() throws IOException;


}
