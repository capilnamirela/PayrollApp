import { Routes } from '@angular/router';
import { Employee } from './employee/employee';
import { FirstPage } from './first-page/first-page';
import { Employment } from './employment/employment';
import { Contract } from './contract/contract';
import { Salary } from './salary/salary';
import { BankAccount } from './bank-account/bank-account';
import { Timesheet } from './timesheet/timesheet';
import { Payslip } from './payslip/payslip';

export const routes: Routes = [

    { path: '', redirectTo: 'payrollApp', pathMatch: 'full' },

    {path: 'payrollApp', component: FirstPage},
    {path: 'payrollApp/employee', component: Employee},
    {path: 'payrollApp/employment', component: Employment},
    {path: 'payrollApp/contract', component: Contract},
    {path: 'payrollApp/salary', component: Salary},
    {path: 'payrollApp/bankAccount', component: BankAccount},
    {path: 'payrollApp/timesheet', component: Timesheet},
    {path: 'payrollApp/salary/payslips/:employeeId', component: Payslip },
    {path: 'payrollApp/salary/payslips', component: Payslip}
    
   
]

