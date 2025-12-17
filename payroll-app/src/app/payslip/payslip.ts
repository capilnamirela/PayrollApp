import { Component, OnInit } from '@angular/core';
import { MatButtonModule } from '@angular/material/button';
import { MatTableModule } from '@angular/material/table';
import { MatPaginatorModule } from '@angular/material/paginator';
import { MatIconModule } from '@angular/material/icon';
import { CommonModule } from '@angular/common';
import { RouterModule, ActivatedRoute } from '@angular/router';
import { PayslipService } from '../services/payslip.service';

@Component({
  selector: 'app-payslip',
  standalone: true,
  imports: [
    MatButtonModule, 
    MatTableModule, 
    MatPaginatorModule, 
    MatIconModule, 
    RouterModule, 
    CommonModule,
    ],
  templateUrl: './payslip.html',
  styleUrls: ['./payslip.css'],
})
export class Payslip implements OnInit{
  employeeId: number | null = null;
  payslips: any[] = [];

  constructor(private route: ActivatedRoute, private payslipService: PayslipService) {}

  ngOnInit(): void {
  this.employeeId = Number(this.route.snapshot.paramMap.get('employeeId'));

  if (this.employeeId) {
    this.loadPayslipForEmployee(this.employeeId);
  } else {
    this.loadAllPayslips();
  }
}

loadPayslipForEmployee(id: number) {
  this.payslipService.getPayslipById(id).subscribe(data => {
    this.payslips = Array.isArray(data) ? data : [data]; // dacă backend-ul trimite un singur obiect, îl punem în listă
  });
}

loadAllPayslips() {
  this.payslipService.getPayslips().subscribe(data => {
    this.payslips = data;
  });

}
}


