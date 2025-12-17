import { Component, Inject, OnInit, ChangeDetectorRef } from '@angular/core';
import { FormGroup, FormControl, Validators, ReactiveFormsModule } from '@angular/forms';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { MatButtonModule } from '@angular/material/button';
import { MatInputModule } from '@angular/material/input';
import { MatDividerModule } from '@angular/material/divider';
import { MatSelectModule } from '@angular/material/select';
import { MatOptionModule } from '@angular/material/core';
import { CommonModule } from '@angular/common';

import { SalaryModel } from '../models/salary';
import { SalaryService } from '../services/salary.service';
import { FormErrorComponent } from '../form-error/form-error';


@Component({
  selector: 'app-add-salary',
  standalone: true,
  imports: [MatButtonModule, MatInputModule, ReactiveFormsModule, MatDividerModule, FormErrorComponent, 
    MatSelectModule, MatOptionModule, CommonModule],
  templateUrl: './add-salary.html',
  styleUrls: ['./add-salary.css','../../styles/add-component.css'],
})
export class AddSalary implements OnInit{

  addingSalary: FormGroup;
  availableEmployeeIds: number[] = [];
  loadingIds: boolean = true;


  constructor(
    public dialogRef: MatDialogRef<AddSalary>,
    @Inject(MAT_DIALOG_DATA) public data: SalaryModel | null,
    private salaryService: SalaryService,
    private cdr: ChangeDetectorRef


  ) {
    this.addingSalary = new FormGroup({
      employeeId: new FormControl(data?.employeeId??'', Validators.required),
      baseSalary: new FormControl(data?.baseSalary??'', [Validators.required, Validators.min(0)]),
      otherBenefits: new FormControl(data?.otherBenefits??'',[Validators.required, Validators.min(0)]),
      mealVouchers: new FormControl(data?.mealVouchers??'', [Validators.required, Validators.min(0)]),
      validFrom: new FormControl(data?.validFrom??'', Validators.required),
      validTo: new FormControl(data?.validTo??'', Validators.required)
    });

      if (data) {
      this.addingSalary.get('employeeId')?.disable();
      this.loadingIds = false;
    }

  }

  ngOnInit(): void {
    if (!this.data) { // doar pentru ADD
      this.salaryService.getAvailableEmployeeIds().subscribe({
      next: ids => {
      this.availableEmployeeIds = ids;
      this.loadingIds = false;
      this.cdr.detectChanges();
      },
      error: err => {
      console.error('Error fetching IDs:', err);
      this.loadingIds = false;
      this.cdr.detectChanges();
      }
      });
    } else {
      this.loadingIds = false;
    }
    }

  
  onSubmit(): void {
    if (this.addingSalary.invalid) return;

    const salaryData = this.addingSalary.value;
    
    this.dialogRef.close({
      event: this.data ? 'update' : 'add',
      data: salaryData
    });
  }

  onCancel(): void {
    this.dialogRef.close({ event: 'cancel' });
  }
}
