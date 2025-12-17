import { Component, signal } from '@angular/core';
import { RouterOutlet, Router } from '@angular/router';
//import { Employee} from './employee/employee';
//import { Employment} from './employment/employment';
//import { Contract } from './contract/contract';
//import { Salary } from './salary/salary';
//import { BankAccount } from './bank-account/bank-account';
//import { Timesheet } from './timesheet/timesheet';
//import { Payslip } from './payslip/payslip';


@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet],
  templateUrl: './app.html',
  styleUrl: './app.css'
})

export class App {

 
   title = 'salary-app';
   //protected readonly title = signal('payroll-app');
}


 
